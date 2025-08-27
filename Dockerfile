FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN chmod +x ./mvnw && ./mvnw -DskipTests clean install

CMD ["./mvnw", "spring-boot:run"]
