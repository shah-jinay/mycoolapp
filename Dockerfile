# =====================================
# STAGE 1
# Build React frontend
# =====================================

FROM node:22-alpine AS frontend-build

WORKDIR /workspace/frontend

COPY frontend/package.json .
COPY frontend/package-lock.json .

RUN npm ci

COPY frontend/ .

RUN npm run build


# =====================================
# STAGE 2
# Build Spring Boot backend
# =====================================

FROM eclipse-temurin:21-jdk-alpine AS backend-build

WORKDIR /workspace

COPY .mvn .mvn
COPY mvnw .
COPY pom.xml .

RUN chmod +x mvnw

COPY src src

# Copy the built React application into
# Spring Boot's static resources folder
COPY --from=frontend-build /workspace/frontend/dist/ src/main/resources/static/

RUN ./mvnw --batch-mode clean package -DskipTests


# =====================================
# STAGE 3
# Runtime image
# =====================================

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=backend-build /workspace/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]