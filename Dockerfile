FROM bellsoft/liberica-openjdk-alpine:21
COPY target/retflix-0.0.1-SNAPSHOT.jar retflix-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java", "-jar", "retflix-0.0.1-SNAPSHOT.jar"]