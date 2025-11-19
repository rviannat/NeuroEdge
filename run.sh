#!/usr/bin/env bash
set -e
echo "NeuroEdge - building..."
mvn -q -U -DskipTests clean package
echo "Run NeuroEdge..."
java -Xmx2g -cp target/neuroedge-3.0.0-jar-with-dependencies.jar com.ai.neuroedge.core.NeuroEdgeMain
