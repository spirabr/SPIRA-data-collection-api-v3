import os
import shutil
import sys
import argparse
from datetime import datetime
from pathlib import Path
from dotenv import load_dotenv
import pandas as pd
from sqids import Sqids
from sqlalchemy import create_engine, text

local_env = Path("../env/local.env")
if local_env.exists():
    load_dotenv(dotenv_path=local_env)
else:
    load_dotenv()

DB_USER = os.getenv("POSTGRES_USERNAME", "postgres")
DB_PASS = os.getenv("POSTGRES_PASSWORD", "password")
DB_HOST = os.getenv("POSTGRES_URL", "localhost")
DB_PORT = os.getenv("POSTGRES_PORT", "5432")
DB_NAME = os.getenv("POSTGRES_DATABASE", "spira_local")

UPLOAD_PATH = os.getenv("UPLOAD_PATH", "dados_locais")

DATABASE_URL = f"postgresql://{DB_USER}:{DB_PASS}@{DB_HOST}:{DB_PORT}/{DB_NAME}"
engine = create_engine(DATABASE_URL)

sqids = Sqids(min_length=10)

def parse_args():
    """Configura e processa os argumentos de linha de comando para filtragem e saida"""
    parser = argparse.ArgumentParser(
        description="Script de exportação dos dados do SPIRA-BM com filtros temporais"
    )
    parser.add_argument(
        "-s",
        "--start-date",
        type=str,
        default=None,
        help="Data inicial no formato AAAA-MM-DD (Ex. 2007-01-10)"
    )
    parser.add_argument(
        "-e",
        "--end-date",
        type=str,
        default=None,
        help="Data final no formato AAAA-MM-DD (Ex. 2007-01-10)"
    )
    parser.add_argument(
        "-o",
        "--output-path",
        type=str,
        required=True,
        help="Caminho do diretorio de saida"
    )
    parser.add_argument(
        "-f",
        "--force",
        action="store_true",
        default=False,
        help="Força a escrita no diretório de saida"
    )

    return parser.parse_args()

def validar_e_formatar_data(date_str: str, label:str) -> str | None:
    """Valida a data e garante a saída no formato AAAA-MM-DD (ISO)"""
    date = datetime.strptime(date_str, "%Y-%m-%d")
    return date.strftime("%Y-%m-%d")

def prepara_diretorio_de_saida(output_dir: str, force: bool = False):
    """Valida a pasta de saida protegendo contra gravaçoes acidentais em diretórios nao vazios"""
    output_path = Path(output_dir)

    if output_path.exists() and any(output_path.iterdir()):
        if not force:
            print(
                f"Error: The output directory '{output_dir}' is not empty\n"
                f"Use the -f (or --force) flag to authorize writing to this folder."
            )
            sys.exit(1)

    output_path.mkdir(parents=True, exist_ok=True)


def gerar_hash(patient_id: int) -> str:
    """Gera códigos hash para cada paciente"""
    return sqids.encode([patient_id])

def extrair_patient_collection(
        start_date: str = None, end_date: str = None
) -> pd.DataFrame:
    """Extrai os dados de patient_collection aplicando os filtros de data fornecido"""

    query = """
        SELECT
            pc.id AS patient_id,
            pa.id AS audio_id,
            pa.audio_type,
            pa.file_path AS raw_file_path,
            pc.collection_site,
            pc.collection_date,
            pc.age,
            g.gender,
            e.level AS education,
            s.status AS smoker_status,
            st.name AS study_type,
            pc.saturation,
            pc.other_comorbidities
        FROM patient_collection pc
        INNER JOIN patient_audio pa ON pc.id = pa.patient_collection_id
        LEFT JOIN gender g ON pc.gender_id = g.id
        LEFT JOIN education e ON pc.education_id = e.id
        LEFT JOIN smoker s ON pc.smoker_id = s.id
        LEFT JOIN study_type st ON pc.study_type_id = st.id
        WHERE 1=1
    """

    params = {}

    if start_date:
        query += "\nAND pc.collection_date >= :start_date"
        params["start_date"] = f"{start_date} 00:00:00"

    if end_date:
        query += "\nAND pc.collection_date <= :end_date"
        params["end_date"] = f"{end_date} 23:59:59"

    query += "\n ORDER BY pc.id ASC"

    with engine.connect() as conn:
        df_patient_collection = pd.read_sql(
            text(query),
            con=conn,
            params=params
        )

    if not df_patient_collection.empty:
        df_patient_collection["patient_id"] = df_patient_collection["patient_id"].apply(gerar_hash)

    return  df_patient_collection

def processar_e_copiar_audios(
        df: pd.DataFrame, output_dir: str, audio_input_dir: str = UPLOAD_PATH
) -> list[str] | None:
    """Salva os áudios em disco e retorna a lista de caminhos relativos"""
    if df.empty:
        return None

    output_path = Path(output_dir)
    audios_path = output_path / "audios"
    audios_path.mkdir(parents=True, exist_ok=True)

    base_audio_input = Path(audio_input_dir)
    relative_audios_path = []

    df["audio_type"] = df["audio_type"].fillna("desconhecido").replace("", "desconhecido")

    for _, row in df.iterrows():
        patient_hash = row["patient_id"]
        audio_type = row["audio_type"]
        raw_path  = row["raw_file_path"]

        patient_folder = audios_path / patient_hash
        patient_folder.mkdir(parents=True, exist_ok=True)

        filename = f"{patient_hash}_{audio_type}.wav"
        destination_file = patient_folder / filename

        relative_path = Path("audios") / patient_hash / filename

        if raw_path:
            direct_path = Path(raw_path)
            mapped_path = base_audio_input / direct_path.name

            if mapped_path.exists():
                shutil.copy2(mapped_path, destination_file)
                relative_audios_path.append(str(relative_path))
            else:
                relative_audios_path.append(None)
        else:
            relative_audios_path.append(None)

    return relative_audios_path

def processar_e_salvar_dataframe(
        df: pd.DataFrame, audio_path_list: list[str], output_dir: str
):
    """Higieniza e exporta o Dataframe para um CSV"""
    if df.empty:
        return

    df_final = df.rename(columns={"patient_id" : "patient_hash"})
    df_final["audio_path"] = audio_path_list

    remove_columns = ["audio_id", "raw_file_path"]
    df_final:pd.DataFrame = df_final.drop(columns=remove_columns, errors="ignore")

    output_path = Path(output_dir)
    csv_path = output_path / "patient_collection.csv"

    df_final.to_csv(csv_path, index=False, sep=",", encoding="utf-8")

    print(f"Data successfully exported to {csv_path.resolve()}")

def main():
    args = parse_args()
    start_date, end_date = None, None

    if args.start_date:
        try:
            start_date = validar_e_formatar_data(args.start_date, "start-date")
        except ValueError:
            print(f"invalid format for start-date: {args.start_date}")
            sys.exit(1)
    if args.end_date:
        try:
            end_date = validar_e_formatar_data(args.end_date, "end-date")
        except ValueError:
            print(f"invalid format for end-date: {args.end_date}")
            sys.exit(1)

    prepara_diretorio_de_saida(args.output_path, args.force)

    df = extrair_patient_collection(start_date, end_date)

    if df.empty:
        print("No results for the applied filters ")
        return

    caminhos_de_audio = processar_e_copiar_audios(df, output_dir=args.output_path)

    processar_e_salvar_dataframe(df, caminhos_de_audio, output_dir=args.output_path)

if __name__ == "__main__":
    main()