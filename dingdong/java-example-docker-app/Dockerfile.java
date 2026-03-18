FROM shared-docker-remote.artifactory.int.bell.ca/maven:3-eclipse-temurin-17
ARG HTTP_PROXY
ARG HTTPS_PROXY
RUN apt update && apt install make