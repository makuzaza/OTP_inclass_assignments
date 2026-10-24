FROM maven:3.9.6-eclipse-temurin-17
WORKDIR /app
COPY pom.xml .
COPY . /app
RUN mvn package -DskipTests
CMD ["java", "-jar", "target/OTP2_inclass1_assignment_inclass1_Localization_Maria_Kuznetsova-1.0-SNAPSHOT.jar"]
