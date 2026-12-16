FROM eclipse-temurin:21-jre
WORKDIR /app

# Se o Maven gerar mais de um .jar em target/, evite pegar *.original.jar
COPY target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]