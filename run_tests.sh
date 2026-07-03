#!/bin/bash
cd "/home/mleal/Area de trabalho/SistemaBiblioteca"
mvn test -B > mvn_test_result.txt 2>&1
echo "EXIT_CODE=$?" >> mvn_test_result.txt
