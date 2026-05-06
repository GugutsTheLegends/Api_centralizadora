FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Cria pasta para bibliotecas e baixa o JSON JAR
RUN mkdir -p /app/lib
ADD https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar /app/lib/json.jar

# Copia o código para a pasta correta (meu_worker) e compila com o Classpath (-cp)
COPY Main.java meu_worker/Main.java
RUN javac -cp /app/lib/json.jar meu_worker/Main.java

# Copia o script de loop
COPY entrypoint.sh /entrypoint.sh
RUN chmod +x /entrypoint.sh
RUN javac -cp /app/lib/json.jar /app/meu_worker/Main.java

ENTRYPOINT ["/entrypoint.sh"]