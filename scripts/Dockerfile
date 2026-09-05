ARG PYTHON_VERSION=3.14.7
ARG DEBIAN_DISTRO=slim-trixie
ARG UV_VERSION=0.12.5

FROM ghcr.io/astral-sh/uv:${UV_VERSION} AS uv_provider
FROM python:${PYTHON_VERSION}-${DEBIAN_DISTRO}


# instalar o uv usando a imagem oficial do astral
COPY --from=uv_provider /uv /uvx /bin/

WORKDIR /app

COPY pyproject.toml uv.lock ./

RUN uv sync --frozen --no-cache --no-install-project

COPY . .

ENTRYPOINT ["uv", "run", "python", "src/scripts/export_dataset.py"]
