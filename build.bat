@echo off
cd /d D:\git\algebraphysicsflows
mvn clean compile 2>&1 | findstr "ERROR"
