#!/bin/bash

# Compile
javac -cp "postgresql-42.7.4.jar" MyStore.java

# Run
java -cp ".:postgresql-42.7.4.jar" MyStore
