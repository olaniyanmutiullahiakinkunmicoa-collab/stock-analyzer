# ---------- Stage 1 ----------

FROM eclipse-temurin:21-jdk As  builder


WORKDIR /app


COPY target/stock-analyzer-1.0-SNAPSHOT.jar app.jar

# ---------- Stage 2 ----------
FROM eclipse-temurin:21-jre


WORKDIR /app

COPY --from=builder /app/app.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar" ]

