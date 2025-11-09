#!/bin/bash

# Script para executar todos os testes JUnit

echo "=========================================="
echo "  SISTEMA DE TESTES AUTOMATIZADOS"
echo "  Student Management System"
echo "=========================================="
echo ""

# Define diretórios
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SRC_DIR="$PROJECT_DIR/src"
TEST_DIR="$PROJECT_DIR/test"
BIN_DIR="$PROJECT_DIR/bin"
LIB_DIR="$PROJECT_DIR/lib"

# Cria diretório bin se não existir
mkdir -p "$BIN_DIR"
mkdir -p "$LIB_DIR"

# Verifica se o JUnit está instalado
JUNIT_JAR="$LIB_DIR/junit-4.13.2.jar"
HAMCREST_JAR="$LIB_DIR/hamcrest-core-1.3.jar"

if [ ! -f "$JUNIT_JAR" ]; then
    echo "📦 Baixando JUnit 4.13.2..."
    curl -L "https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar" -o "$JUNIT_JAR"
fi

if [ ! -f "$HAMCREST_JAR" ]; then
    echo "📦 Baixando Hamcrest Core 1.3..."
    curl -L "https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar" -o "$HAMCREST_JAR"
fi

echo ""
echo "🔨 Compilando código fonte..."
javac -d "$BIN_DIR" -cp "$BIN_DIR" "$SRC_DIR"/*.java

if [ $? -ne 0 ]; then
    echo "❌ Erro ao compilar código fonte!"
    exit 1
fi

echo "✅ Código fonte compilado com sucesso!"
echo ""
echo "🔨 Compilando testes..."
javac -d "$BIN_DIR" -cp "$BIN_DIR:$JUNIT_JAR:$HAMCREST_JAR" "$TEST_DIR"/*.java

if [ $? -ne 0 ]; then
    echo "❌ Erro ao compilar testes!"
    exit 1
fi

echo "✅ Testes compilados com sucesso!"
echo ""
echo "🧪 Executando testes..."
echo ""

# Executa os testes e captura a saída
cd "$BIN_DIR"
OUTPUT=$(java -cp ".:$JUNIT_JAR:$HAMCREST_JAR" TestRunner 2>&1)
TEST_EXIT_CODE=$?

# Exibe a saída completa
echo "$OUTPUT"

echo ""
echo "=========================================="
echo "  RESUMO DOS TESTES"
echo "=========================================="
echo ""

# Extrai informações do output
TOTAL=$(echo "$OUTPUT" | grep "Total de testes executados:" | grep -o '[0-9]*')
SUCESSO=$(echo "$OUTPUT" | grep "Testes bem-sucedidos:" | grep -o '[0-9]*')
FALHA=$(echo "$OUTPUT" | grep "Testes com falha:" | grep -o '[0-9]*')

if [ ! -z "$TOTAL" ]; then
    echo "📊 Total de testes: $TOTAL"
    echo "✅ Testes com sucesso: $SUCESSO"
    echo "❌ Testes com falha: $FALHA"
    
    if [ "$FALHA" -gt 0 ]; then
        PERCENT=$(awk "BEGIN {printf \"%.1f\", ($SUCESSO/$TOTAL)*100}")
        echo "📈 Taxa de sucesso: $PERCENT%"
    else
        echo "📈 Taxa de sucesso: 100%"
    fi
fi

echo ""
if [ $TEST_EXIT_CODE -eq 0 ]; then
    echo "🎉 ✅ TODOS OS TESTES PASSARAM!"
else
    echo "⚠️  ❌ ALGUNS TESTES FALHARAM - Verifique os detalhes acima"
fi
echo ""

exit $TEST_EXIT_CODE
