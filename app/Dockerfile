# Stage 1: Build
FROM maven:3-amazoncorretto-27 AS builder

WORKDIR /build

COPY pom.xml .

RUN mvn -B dependency:go-offline

COPY src ./src

RUN mvn -B clean package


# Stage 2: Runtime
FROM amazoncorretto:27-al2023-headless AS runtime

RUN dnf install -y shadow-utils curl-minimal \
    && dnf clean all \
    && groupadd -g 10001 user \
    && useradd -u 10001 -g user -m user

WORKDIR /app

COPY --from=builder --chown=user:user /build/target/*.jar app.jar

USER user

EXPOSE 8080

HEALTHCHECK --interval=10s --timeout=3s --start-period=30s --retries=3 \
    CMD curl -fsS http://localhost:8080/actuator/health || exit 1

STOPSIGNAL SIGTERM

ENTRYPOINT ["java", "-jar", "app.jar"]