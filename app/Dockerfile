# Image Java 21
FROM eclipse-temurin:21-jre

# Répertoire de travail
WORKDIR /app

# Copier le JAR généré par Maven
COPY target/*.jar app.jar

# Port de l'application
EXPOSE 8080

# Configuration par défaut
ENV APP_VERSION=v1
ENV SERVER_PORT=8080
ENV FEATURE_ADVANCED_SEARCH=false

# Démarrer Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]