FROM maven:3.9.6-eclipse-temurin-17
WORKDIR /app
COPY pom.xml .
COPY . /app
RUN mvn package
CMD ["java", "-jar", "target/OTP1_inclass4_assignment_Docker_Maria_Kuznetsova-1.0-SNAPSHOT.jar"]