FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY . .
RUN mkdir -p out data && javac -encoding UTF-8 -d out src/beasiswa/*.java
CMD ["java", "-cp", "out", "beasiswa.WebMain"]
