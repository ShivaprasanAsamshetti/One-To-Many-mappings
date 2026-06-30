FROM eclipse-temurin-21-jdk
WORKDIR /app
COPY target/one-to-many-mapping app.jar
Expose 8080
ENTRYPOINT["java","-jar","app.jar"]