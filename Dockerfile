FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/git-cicd-practice-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-cp", "app.jar", "com.practice.Main"]