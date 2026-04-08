FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY . .
RUN javac LoginService.java Main.java
CMD ["java", "Main"]