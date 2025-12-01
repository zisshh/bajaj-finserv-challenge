#!/bin/sh
# Maven Wrapper script for Unix-like systems
# Downloads and caches Maven, then runs it

set -e

MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$(cd "$(dirname "$0")" && pwd)}"
MAVEN_WRAPPERJAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

# URL for downloading Maven wrapper jar if not present
WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

# Download wrapper jar if it doesn't exist
if [ ! -f "$MAVEN_WRAPPERJAR" ]; then
    echo "Downloading Maven wrapper..."
    if command -v curl > /dev/null; then
        curl -sL "$WRAPPER_URL" -o "$MAVEN_WRAPPERJAR"
    elif command -v wget > /dev/null; then
        wget -q "$WRAPPER_URL" -O "$MAVEN_WRAPPERJAR"
    else
        echo "Error: curl or wget is required to download Maven wrapper"
        exit 1
    fi
fi

# Get Maven distribution URL from properties
if [ -f "$MAVEN_WRAPPER_PROPERTIES" ]; then
    MAVEN_DIST_URL=$(grep "distributionUrl" "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2)
fi

MAVEN_DIST_URL="${MAVEN_DIST_URL:-https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip}"

# Maven home directory
MAVEN_HOME="$HOME/.m2/wrapper/dists/apache-maven-3.9.6"

# Download and extract Maven if not present
if [ ! -d "$MAVEN_HOME" ]; then
    echo "Downloading Maven distribution..."
    mkdir -p "$HOME/.m2/wrapper/dists"
    MAVEN_ZIP="$HOME/.m2/wrapper/dists/maven.zip"
    
    if command -v curl > /dev/null; then
        curl -sL "$MAVEN_DIST_URL" -o "$MAVEN_ZIP"
    elif command -v wget > /dev/null; then
        wget -q "$MAVEN_DIST_URL" -O "$MAVEN_ZIP"
    fi
    
    echo "Extracting Maven..."
    unzip -q "$MAVEN_ZIP" -d "$HOME/.m2/wrapper/dists"
    rm "$MAVEN_ZIP"
fi

# Run Maven
exec "$MAVEN_HOME/bin/mvn" "$@"

