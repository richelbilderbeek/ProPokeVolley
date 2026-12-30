#!/bin/bash
#
# Build the game, in the folder 'build'.
# Needs a JDK and Processing: run './download_processing.sh' first
#
# Usage, from the project root:
#
#   ./build.sh
#   java -cp build/propokevolley.jar:build/core.jar propokevolley
set -e

if [ ! -e processing-4.3 ]
then
  echo "Processing not found, run './download_processing.sh' first"
  exit 1
fi

# Processing needs the sketch in a folder with the same name
rm -rf build
mkdir -p build/sketch/propokevolley
cp propokevolley.pde build/sketch/propokevolley/
./processing-4.3/processing-java --sketch="${PWD}/build/sketch/propokevolley" --output="${PWD}/build/classes" --force --build

cp processing-4.3/core/library/core.jar build/
jar --create --file build/propokevolley.jar --main-class propokevolley -C build/classes propokevolley.class
