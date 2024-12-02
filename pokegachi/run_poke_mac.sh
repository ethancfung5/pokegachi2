#!/bin/zsh
cd "$(dirname "$0")" || exit
chmod 755 group9-1.0-SNAPSHOT-shaded.jar
java -jar group9-1.0-SNAPSHOT-shaded.jar
