
# Etapa 1: compilación con Java 21
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Copiar todo el proyecto Maven
COPY . .

# Dar permisos al wrapper y compilar
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Etapa 2: ejecución
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
