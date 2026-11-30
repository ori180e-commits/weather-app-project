param(
    [string]$TomcatHome = "C:\apache-tomcat-9.0.118"
)

$ErrorActionPreference = "Stop"
$projectDir = $PSScriptRoot

if (-not (Test-Path (Join-Path $TomcatHome "bin\catalina.bat"))) {
    throw "Tomcat was not found at $TomcatHome"
}

if (-not $env:JAVA_HOME) {
    $javaHome = "C:\Program Files\Java\jdk-23"
    if (-not (Test-Path (Join-Path $javaHome "bin\java.exe"))) {
        throw "JAVA_HOME could not be resolved. Set JAVA_HOME before running this script."
    }
    $env:JAVA_HOME = $javaHome
}
$env:CATALINA_HOME = $TomcatHome
$env:CATALINA_BASE = $TomcatHome

if (-not $env:WEATHERAPP_ADMIN_USERNAME) {
    $env:WEATHERAPP_ADMIN_USERNAME = Read-Host "Admin username"
}
if (-not $env:WEATHERAPP_ADMIN_PASSWORD) {
    $securePassword = Read-Host "Admin password (1-50 characters)" -AsSecureString
    if ($securePassword.Length -lt 1 -or $securePassword.Length -gt 50) {
        throw "The admin password must be between 1 and 50 characters."
    }
    $passwordPointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)
    try {
        $env:WEATHERAPP_ADMIN_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($passwordPointer)
    } finally {
        [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($passwordPointer)
    }
}
if ($env:WEATHERAPP_ADMIN_USERNAME.Length -gt 50) {
    throw "The admin username must be at most 50 characters."
}

Set-Location $projectDir
mvn clean package
if ($LASTEXITCODE -ne 0) {
    throw "The Maven build failed."
}

$webapps = Join-Path $TomcatHome "webapps"
$warSource = Join-Path $projectDir "target\weatherapp.war"
$warTarget = Join-Path $webapps "weatherapp.war"
Copy-Item $warSource $warTarget -Force

$unpacked = Join-Path $webapps "weatherapp"
if (Test-Path $unpacked) {
    Remove-Item $unpacked -Recurse -Force
}

Write-Host "Starting Tomcat at http://localhost:8080/weatherapp/"
& (Join-Path $TomcatHome "bin\startup.bat")
