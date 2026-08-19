import os
import sys
import argparse
from datetime import datetime
import pandas as pd
from sqids import Sqids
from sqlalchemy import create_engine, text

#fazer ele pegar o env

DB_USER = os.getenv("POSTGRES_USERNAME", "postgres")
DB_PASS = os.getenv("POSTGRES_PASSWORD", "password123")
DB_HOST = os.getenv("POSTGRES_URL", "localhost")
DB_PORT = os.getenv("POSTGRES_PORT", "5432")
DB_NAME = os.getenv("POSTGRES_DATABASE", "spira_local")

DATABASE_URL = f"postgresql://{DB_USER}:{DB_PASS}@{DB_HOST}:{DB_PORT}/{DB_NAME}"
engine = create_engine(DATABASE_URL)

sqids = Sqids(min_length=10)

def teste_funcionamento_uv():
    print("Hellow World!")

def teste_funcionamento_url():
    print(DATABASE_URL)

def teste_conexao_com_banco():
    try:
        with engine.connect() as conn:
            result = conn.execute(text("SELECT * FROM;")).scalar()
            print("Conectado com sucesso ao PostgreSQL!")
            print(f"Versão do Banco: {result.split()[0]} {result.split()[1]}\n")
    except Exception as e:
        print(f"Falha ao conectar no banco: {e}")


def parse_args():
    """Configura e processa os argumentos de linha de comando para filtragem"""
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

    return parser.parse_args()

def validar_e_formatar_data(date_str: str, label:str) -> str | None:
    """Valida a data e garante a saída no formato AAAA-MM-DD (ISO)"""
    date = datetime.strptime(date_str, "%Y-%m-%d")
    return date.strftime("%Y-%m-%d")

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
            pc.identifier,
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

    df_patient_collection["patient_id"] = df_patient_collection["patient_id"].apply(gerar_hash)

    df_patient_collection = df_patient_collection.drop(columns=["identifier"])

    return  df_patient_collection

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

    df = extrair_patient_collection(start_date, end_date)



if __name__ == "__main__":
    main()