FROM eclipse-temurin:17-jdk
LABEL authors="cmarl"
WORKDIR /app
COPY target/*.jar app.jar
ENV DEMO=algomvnm
ENTRYPOINT ["java", "-jar", "app.jar"]