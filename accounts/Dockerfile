FROM openjdk:21-slim-bullseye

LABEL authors="alex.guandaru"

# Install wget and curl
RUN apt-get update && apt-get install -y wget curl && rm -rf /var/lib/apt/lists/*

COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar


ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]