#!/usr/bin/env bash

# Download JEE API jar once for compilation (WildFly provides it at runtime)
if [ ! -f lib/jakartaee-api.jar ]; then
    mkdir -p lib
    curl -o lib/jakartaee-api.jar https://repo1.maven.org/maven2/jakarta/platform/jakarta.jakartaee-api/10.0.0/jakarta.jakartaee-api-10.0.0.jar
fi

# Compile
mkdir -p target/classes
javac -cp lib/jakartaee-api.jar -d target/classes $(find src/main/java -name "*.java")

# Package WAR
mkdir -p target/war/WEB-INF/classes
cp -r target/classes/* target/war/WEB-INF/classes/
cp -r src/main/webapp/WEB-INF/* target/war/WEB-INF/
mkdir -p target/war/WEB-INF/classes/META-INF
cp src/main/resources/META-INF/persistence.xml target/war/WEB-INF/classes/META-INF/
jar -cf deployments/jee-practice.war -C target/war .

echo "Done → deployments/jee-practice.war"
