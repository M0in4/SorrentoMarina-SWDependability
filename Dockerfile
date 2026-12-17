# syntax=docker/dockerfile:1

# Pinned base images
ARG MAVEN_IMAGE=maven:3.9.16-eclipse-temurin-21-noble
ARG TOMCAT_IMAGE=tomcat:11.0.30-jre21-temurin-noble

# Build stage (WAR is platform independent)
FROM --platform=$BUILDPLATFORM ${MAVEN_IMAGE} AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -DskipTests \
        -Daether.connector.connectTimeout=20000 \
        -Daether.connector.requestTimeout=60000 \
        -Daether.connector.http.retryHandler.count=3 \
        package

# Runtime stage
FROM ${TOMCAT_IMAGE}

LABEL org.opencontainers.image.title="SorrentoMarina" \
      org.opencontainers.image.description="SorrentoMarina web application on Tomcat 11 with MySQL" \
      org.opencontainers.image.source="https://github.com/M0in4/SorrentoMarina-SWDependability"

# Non-root user
RUN groupadd --system --gid 10001 sorrento \
 && useradd --system --uid 10001 --gid sorrento --no-create-home --shell /usr/sbin/nologin sorrento \
 && rm -rf /usr/local/tomcat/webapps/* \
 && mkdir -p /usr/local/tomcat/conf/Catalina/localhost \
 && chown -R sorrento:sorrento \
      /usr/local/tomcat/webapps \
      /usr/local/tomcat/logs \
      /usr/local/tomcat/temp \
      /usr/local/tomcat/work \
      /usr/local/tomcat/conf/Catalina

COPY --chmod=0755 docker/setenv.sh /usr/local/tomcat/bin/setenv.sh
COPY --from=build --chown=sorrento:sorrento /build/target/SorrentoMarina-1.0.war /usr/local/tomcat/webapps/ROOT.war

ENV CATALINA_OPTS="-Xmx1024m -Xms512m -server" \
    JAVA_OPTS="-Djava.awt.headless=true -Djava.security.egd=file:/dev/./urandom"

USER sorrento

EXPOSE 8080

# No curl in the image: check the login page with bash
HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
  CMD ["bash", "-c", "exec 3<>/dev/tcp/127.0.0.1/8080 && printf 'GET /SorrentoMarina/login HTTP/1.0\\r\\nHost: localhost\\r\\n\\r\\n' >&3 && head -n 1 <&3 | grep -qE ' (200|202) '"]

CMD ["catalina.sh", "run"]
