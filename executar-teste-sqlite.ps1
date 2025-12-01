# Script para compilar e executar os testes do projeto SQLite
# Autor: Suelen
# Data: 01/12/2025

Write-Host "=== Compilando Projeto VendasDB SQLite ===" -ForegroundColor Cyan
Write-Host ""

# Definir caminhos
$projectRoot = "C:\Users\suele\Desktop\Projeto3\Projeto-VendasDB-SQLite"
$srcMain = "$projectRoot\src\main\java"
$srcTest = "$projectRoot\src\test\java"
$binDir = "$projectRoot\bin"
$libDir = "$projectRoot\lib"

# Criar diretórios se não existirem
if (-not (Test-Path $binDir)) {
    New-Item -ItemType Directory -Path $binDir | Out-Null
    Write-Host "✓ Diretório bin criado" -ForegroundColor Green
}

if (-not (Test-Path $libDir)) {
    New-Item -ItemType Directory -Path $libDir | Out-Null
}

# Verificar se SQLite JDBC driver existe
if (-not (Test-Path "$libDir\sqlite-jdbc-3.47.1.0.jar")) {
    Write-Host "⚠ Driver SQLite não encontrado em $libDir" -ForegroundColor Yellow
    Write-Host "  Baixando driver SQLite JDBC..." -ForegroundColor Yellow
    
    $url = "https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.47.1.0/sqlite-jdbc-3.47.1.0.jar"
    $output = "$libDir\sqlite-jdbc-3.47.1.0.jar"
    
    try {
        Invoke-WebRequest -Uri $url -OutFile $output
        Write-Host "✓ Driver baixado com sucesso!" -ForegroundColor Green
    } catch {
        Write-Host "✗ Erro ao baixar driver. Baixe manualmente de:" -ForegroundColor Red
        Write-Host "  https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.47.1.0/" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host ">>> Compilando código principal..." -ForegroundColor Cyan

# Compilar código principal
$mainFiles = Get-ChildItem -Path $srcMain -Filter *.java -Recurse
$mainFilePaths = $mainFiles.FullName -join " "

if ($mainFilePaths) {
    $compileCmd = "javac -d `"$binDir`" -cp `"$libDir\*`" $mainFilePaths"
    Invoke-Expression $compileCmd
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Código principal compilado com sucesso!" -ForegroundColor Green
    } else {
        Write-Host "✗ Erro ao compilar código principal!" -ForegroundColor Red
        exit 1
    }
}

Write-Host ""
Write-Host ">>> Compilando testes..." -ForegroundColor Cyan

# Compilar apenas TesteConexao.java (não requer JUnit)
$testeConexao = "$srcTest\br\com\suelen\TesteConexao.java"

if (Test-Path $testeConexao) {
    $compileTestCmd = "javac -d `"$binDir`" -cp `"$binDir;$libDir\*`" `"$testeConexao`""
    Invoke-Expression $compileTestCmd
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Teste compilado com sucesso!" -ForegroundColor Green
    } else {
        Write-Host "✗ Erro ao compilar teste!" -ForegroundColor Red
        exit 1
    }
} else {
    Write-Host "✗ Arquivo TesteConexao.java não encontrado!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "=== Executando Testes ===" -ForegroundColor Cyan
Write-Host ""

# Mudar para o diretório do projeto (para criar o .db no lugar certo)
Set-Location $projectRoot

# Executar teste de conexão
$runCmd = "java -cp `"$binDir;$libDir\*`" br.com.suelen.TesteConexao"
Invoke-Expression $runCmd

Write-Host ""

if (Test-Path "$projectRoot\vendasdb.db") {
    Write-Host "✓ Banco de dados criado: vendasdb.db" -ForegroundColor Green
    $dbSize = (Get-Item "$projectRoot\vendasdb.db").Length / 1KB
    Write-Host "  Tamanho: $([math]::Round($dbSize, 2)) KB" -ForegroundColor Cyan
}

Write-Host ""
Write-Host "=== Compilação e Testes Concluídos ===" -ForegroundColor Cyan
