FROM openjdk:22-jdk

WORKDIR /app

COPY /target/*.jar /app/test-app.jar

EXPOSE 1234

ENTRYPOINT ["java","-jar","test-app.jar"]