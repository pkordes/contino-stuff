DOCKER_COMPOSE_RUN  := docker compose run --rm
MAKERUN             := ${DOCKER_COMPOSE_RUN} --entrypoint="make" --service-ports app
CI_ENVIRONMENT_NAME ?= LOCAL
CI_COMMIT_SHORT_SHA	?= foo #$(shell git rev-parse --short HEAD)
IMAGE_REPO			?= shared-templates-docker-dev-local.artifactory.int.bell.ca
IMAGE_NAME			?= javaapp
IMAGE_VERSION		?= ${CI_COMMIT_SHORT_SHA}
IMAGE_FULL_TAG      := ${IMAGE_REPO}/${IMAGE_NAME}:${IMAGE_VERSION}

.DEFAULT_GOAL := help

#-- Standard Targets
.PHONY: help
help: ## Display all Make targets and their short description
	@$(MAKERUN) _help

# Provides a comprehensive list of available commands and their descriptions, helping you to understand their usage and purpose.
.PHONY: _help
_help:
	@echo "Usage: make [target]"
	@echo "Available targets:"
	@grep -hE '^[1-9a-zA-Z_-]+:.*?## .*$$|(^#--)' $(MAKEFILE_LIST) \
	| awk 'BEGIN {FS = ":.*?## "}; {printf "\033[32m %-43s\033[0m %s\n", $$1, $$2}' \
	| sed -e 's/\[32m #-- /[33m/'

.PHONY: build
build: ## Build application for hosting, may be used in a container later
	@$(MAKERUN) _build

# This section contains the necessary commands for building the application, which may include compiling code, bundling
# dependencies, optimizing assets, and creating distributable packages. These commands will be executed in docker container
# Example.: npm run install, npm run build, go mod download, etc...
.PHONY: _build
_build:
	@mvn -s settings.xml clean
	@mvn -s settings.xml package

.PHONY: deploy
deploy: ## Deploy app to environment
	@$(MAKERUN) _deploy

.PHONY: _deploy
_deploy:
	@echo "I DEPLOYED TO $(CI_ENVIRONMENT_NAME)"

.PHONY: test-code
test-code: ## Unit test application
	@$(MAKERUN) _test-code

# This section contains the necessary commands for performing unit tests on the application, which validate the behavior
# and functionality of individual units or components of the code. These commands may include setting up test environments,
# running automated test suites, generating test reports, and analyzing code coverage.
# Example.: npm run test, go test, etc...
.PHONY: _test-code
_test-code:
	@mvn -s settings.xml clean
	@mvn -s settings.xml test

# This step involves creating a build artifact for the application, which may include packaging the compiled code,
# dependencies, and other required assets into a container image, such as a Docker image.
.PHONY: create-artifact
create-artifact: ## Create artifact (docker image, build artifact, helm chart, etc...)
	@echo "Creating artifact"
	@$(MAKERUN) _create-artifact
	docker build . -t ${IMAGE_FULL_TAG}

.PHONY: _create-artifact
_create-artifact:
	@mvn -s settings.xml package -Dmaven.test.skip

# This step involves publishing the previously created build artifact, such as a Docker image, to a registry or repository,
# making it available for deployment to target environments. By publishing the build artifact, developers can ensure that the
# application is easily accessible and deployable, regardless of the target environment or infrastructure.
.PHONY: publish-artifact
publish-artifact: ## Push artifact (docker image, build artifact, helm chart, etc...)
	@echo "Pushing artifact"
	@$(MAKERUN) _publish-artifact
	docker push ${IMAGE_FULL_TAG}

.PHONY: _publish-artifact
_publish-artifact:
	@mvn -s settings.xml versions:set -DnewVersion=$(BUILD_VERSION)
	@mvn -s settings.xml deploy -Dmaven.test.skip

.PHONY: test-artifact
test-artifact: ## Test the artifact
	@$(MAKERUN) _test-artifact

# This step involves running scans or tests on the previously created build artifact, such as a Docker image or binary, to
# ensure that it meets the desired quality, security, and compliance standards. The scans or tests may include vulnerability
# assessments, code analysis, performance testing, and other checks that are specific to the application or environment
.PHONY: _test-artifact
_test-artifact:
	@echo "Running static artifact scans"

.PHONY: tag-properties
tag-properties: ## Add properties to Jfrog Artifactory
	@$(DOCKER_COMPOSE_RUN) add-property

# This step involves running verification checks on the application, to ensure that it meets the desired quality, security, and compliance standards.
# The verification process may include code reviews, security scans, vulnerability assessments, performance testing, and other checks
# that are specific to the application or environment. By running verification checks, developers can identify and mitigate potential issues
# before the application is deployed to production or staging environments, reducing the risk of downtime or security breaches
.PHONY: verify
verify: ## Runs all verifications
	@echo "Running verifications"
	@$(MAKERUN) _verify

.PHONY: _verify
_verify:
	@echo "Running all verifications"

# This step involves deploying the application to a target environment, such as a production or staging environment,
# where it can be accessed and used by end-users. The deployment process may include configuring the infrastructure,
# setting up dependencies, migrating data, and other tasks that are specific to the target environment.
.PHONY: run
run: ## Deploy app to environment
	@$(MAKERUN) _run

.PHONY: _run
_run:
	@mvn spring-boot:run

# This step involves testing the deployed application in the target environment, to ensure that it behaves as intended and meets
# the desired quality standards. The testing process may include functional testing, performance testing, security testing, and other
# checks that are specific to the application or environment. By testing the deployed application, developers can identify and fix
# potential issues before they impact end-users, ensuring a smooth and reliable user experience.
.PHONY: test-deploy
test-deploy: ## Test the deployed app
	@echo "Testing application deployment"

.PHONY: _test-deploy
_test-deploy:
	@echo "I TESTED the DEPLOY TO $(CI_ENVIRONMENT_NAME)"

.PHONY: shell
shell: ## Starts bash shell in Maven container
	@${DOCKER_COMPOSE_RUN} --entrypoint="/bin/sh" --service-ports app
