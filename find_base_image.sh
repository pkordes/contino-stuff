#!/bin/bash

# Script to extract the base image from a Docker image's history

# Function to display usage information
usage() {
  echo "Usage: $0 <image-name>"
  echo "Example: $0 my-image:latest"
  exit 1
}

# Check if an image name is provided
if [ $# -ne 1 ]; then
  usage
fi

IMAGE_NAME="$1"

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
  echo "Error: Docker is not installed or not in PATH."
  exit 1
fi

# Check if the image exists locally
if ! docker image inspect "$IMAGE_NAME" > /dev/null 2>&1; then
  echo "Error: Docker image '$IMAGE_NAME' not found locally."
  exit 1
fi

# Extract the base image from the image history
BASE_IMAGE=$(docker history --no-trunc "$IMAGE_NAME" | tail -n 1 | awk '{print $1}')

# Handle cases where the base image might be an image ID
# Attempt to get the image name from the image ID
if [[ "$BASE_IMAGE" =~ ^sha256: ]]; then
  BASE_IMAGE_NAME=$(docker images --no-trunc | grep "$BASE_IMAGE" | awk '{print $1 ":" $2}')

  if [ -z "$BASE_IMAGE_NAME" ]; then
    echo "Base Image ID: $BASE_IMAGE"
  else
    echo "Base Image: $BASE_IMAGE_NAME"
  fi
else
  echo "Base Image: $BASE_IMAGE"
fi
