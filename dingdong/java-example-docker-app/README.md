# Getting started

This is a demonstration of a Java application showcasing the implementation of the 3 Musketeers design pattern.
The application is a SpringBoot API "hello world" application, that is compiled into a war file and distributed via Maven registry.

This repository contains common make targets. These targets follow 3M patterns. To learn more visit [here](https://3musketeers.io/)

## Available make targets

`make help` - provides a comprehensive list of available commands and their descriptions, helping you to understand their usage and purpose.

`make build` - building the application, which may include compiling code, bundling dependencies, optimizing assets, and creating distributable packages.

`make test-code` - performing unit tests on the application, which validate the behavior and functionality of individual units or components of the code.

`make create-artifact` - creating a build artifact for the application, which may include packaging the compiled code, dependencies, and other required assets into a container image, such as a Docker image.

`make publish-artifact` - publishing the previously created build artifact, such as a Docker image, to a registry or repository, making it available for deployment to target environments.

`make test-artifact` - running scans or tests on the previously created build artifact, such as a Docker image or binary, to ensure that it meets the desired quality, security, and compliance standards.

`make tag-properties` - Adding properties to artifact that was previously created and pushed to Jfrog Artifactory.
Required environment variables:
* JFROG_ARTIFACTORY_URL - Jfrog Artifactory URL. Example https://registry.jfrog.io
* JFROG_ARTIFACTORY_USER - Jfrog Artifactory user username
* JFROG_ARTIFACTORY_PASSWORD - Jfrog Artifactory user password
* JFROG_ARTIFACT_PATH - Jfrog Artifactory Repository Path. Example maven-dev-local/com/example/demo/0.0.1/demo-0.0.1.war
* JFROG_ARTIFACT_PROPERTIES - Jfrog Artifactory artifact properties. Multiple values can be separated by using semicolon (;). prop1=value1;prop2=value2

`make verify` - running verification checks on the application, to ensure that it meets the desired quality, security, and compliance standards.

`make run` - Run application locally. When executed, starts a local service that will accept HTTP GET requests at http://localhost:8080/greeting. 
It will respond with a JSON representation of a greeting, as the following listing shows:
```json
{"id":1,"content":"Hello, World!"} 
```
You can customize the greeting with an optional name parameter in the query string, as the following listing shows:

http://localhost:8080/greeting?name=User
The name parameter value overrides the default value of World and is reflected in the response, as the following listing shows:

```json
{"id":1,"content":"Hello, User!"}
```

`make test-deploy` - testing the deployed application in the target environment, to ensure that it behaves as intended and meets the desired quality standards

`make shell` - Starts application container and attaches shell to it

## Notes
When running the `make build` command, ensure that the Docker image used in the docker-compose file includes `make` executable and the necessary 
dependencies and tools for building the application. This may include application-specific stacks, such as Node, Golang, Java, or others.
