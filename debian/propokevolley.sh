#!/bin/sh
folder=/usr/share/propokevolley
exec java -cp "${folder}/propokevolley.jar:${folder}/core.jar" propokevolley "$@"
