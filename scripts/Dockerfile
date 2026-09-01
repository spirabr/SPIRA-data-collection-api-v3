FROM python:3.12-slim

#baixar utilitario e biblioteca C do PostgreSQL,  necessario para o psycopg2
RUN apt-get update && apt-get install -y --no-install-recommends \
    build-essential \
    libpq-dev \
    python3-dev \
    && rm -rf /var/lib/apt/lists/*

# instalar o uv usando a imagem oficial do astral
COPY --from=ghcr.io/astral-sh/uv:latest /uv /uvx /bin/

WORKDIR /app

COPY pyproject.toml uv.lock ./

RUN uv sync --frozen --no-cache --no-install-project

COPY . .

ENTRYPOINT ["uv", "run", "python", "src/scripts/export_dataset.py"]
