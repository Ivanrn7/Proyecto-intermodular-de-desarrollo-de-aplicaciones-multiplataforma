
# Etapa 1: compilar la aplicación
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

COPY src/main/java/es/citafacil .

RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Etapa 2: ejecutar la aplicación
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
