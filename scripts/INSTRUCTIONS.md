# SPIRA-BM — Script de Exportação de Dataset

Este script extrai registros do banco de dados PostgreSQL, aplica anonimização aos identificadores de pacientes e exporta os arquivos de áudio e tabelas agregadas (`patient_collection.csv`).

---

## Parâmetros de Linha de Comando (CLI)

O script aceita argumentos de linha de comando para determinar o intervalo temporal da exportação:

| Parâmetro Longo | Parâmetro Curto | Formato | Descrição |
| :--- | :--- | :--- | :--- |
| `--start-date` | `-s` | `YYYY-MM-DD` | Data inicial do filtro de coletas (inclusiva) |
| `--end-date` | `-e` | `YYYY-MM-DD` | Data final do filtro de coletas (inclusiva) |
| `--output-path` | `-o` | `file path` | Caminho para a saída do script | 
| `--force` | `-f` | | Forçar salvamento em pasta de saída não vazia | 
---

## Pré-requisitos

* **Docker** instalado na máquina host (se for rodar o script por meio do docker).
* **uv** (necessário apenas para execução local direta sem Docker).
* Arquivo de **variáveis de ambiente** (`.env` ou `env/local.env`).

---

## Configuração do Ambiente (`.env`)

Crie o arquivo de ambiente com as credenciais do banco e os caminhos do sistema:

```env
POSTGRES_USERNAME=postgres
POSTGRES_PASSWORD=sua_senha
POSTGRES_URL=localhost
POSTGRES_PORT=5432
POSTGRES_DATABASE=spira_db

UPLOAD_PATH=/var/lib/spira-backend/data (pasta de entrada com os áudios)
OUTPUT_PATH=./output (pasta de saída do script)
```
---
## Como rodar o script

### Via Docker:

#### 1. Docker Puro

Criar imagem:
```imagem
docker build -t (nome da imagem: Ex. spira-export-dataset) .
```
Executar o contâiner:
```executar
docker run --rm \
  --network=host \
  --env-file (caminho da env) \
  -v $(pwd)/output:/app/output \
  -v (caminho da pasta de entrada com áudios) \
  (nome da imagem: Ex. spira-export-dataset) -s 2026-01-01 -e 2026-08-31 -o output
```

#### 2. Docker Compose
Executar:
```executar
docker compose run --rm spira-export-dataset -s 2026-01-01 -e 2026-08-31 -o output
```

**OBS:** No arquivo docker-compose.yaml é necessário atualizar o OUTPUT_PATH e UPLOAD_PATH manualmente ou passe o .env atualizado na linha de comando
```executar
docker compose --env-file ../env/local.env run --rm spira-export-dataset -s 2026-01-01 -e 2026-08-31 -o output
```

### Via UV (Execução Local sem Docker)

**Adicione o arquivo local.env dentro de uma pasta env na raiz do projeto**

Sincronizar e instalar dependências:
```dependencias
uv sync
```
Executar o script:
```executar
uv run python src/scripts/export_dataset.py -s 2026-01-01 -e 2026-08-31 -o output
```

## Estrutura de Saída

Após a execução, os arquivos gerados estarão disponíveis na pasta output/

```estrutura
output/
├── patient_collection.csv
└── audios/
├── patient_1.wav
└── patient_2.wav
```

