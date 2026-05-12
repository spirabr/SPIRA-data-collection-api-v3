# Manual de Atualização do Servidor

## Criar novo Target
````
mvn clean package
````
*Caso seja desejável pular os teste: mvn package -DskipTests*

## Deploy
### 1. Criar nova imagem:
```
docker build --no-cache --network host -t (nome da imagem)
```
*De preferência:spira-backend:v(com número da versão)*

### 2. Congelar servidor atual:unless-stopped
```
docker stop (nome do container) 
docker rename (nome do container) backend-backup
```

### 3. Subir servidor novo:
```
docker run --network=host -e SERVER_PORT=8089 -d --restart unless-stopped --env-file env/local.env --mount type=bind,source=/var/lib/spira-backend/data/,destination=/var/lib/spira-backend/data/ --name=”(nome do container)” (nome da imagem)
```

### 4. Verificar se o servidor subiu:
```
docker ps -a
```
*O nome do container deve aparecer com o status UP*

## Em caso de erro
### 1. Verificar o motivo do erro:
```
docker logs (nome do container)
```

### 2. Restaurar backup:

- Destruir container que deu erro:
```
docker rm (nome do container)
```
- Devolver nome original ao backup:
```
docker rename backend-backup (nome original)
```
- Ligar backend novamente:
```
docker start (nome do container)
```
