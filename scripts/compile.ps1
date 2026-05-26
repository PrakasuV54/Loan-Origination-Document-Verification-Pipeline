if (-not (Test-Path out)) { New-Item -ItemType Directory out | Out-Null }
$files = (Get-ChildItem -Recurse src -Filter *.java).FullName
$javac = 'C:\Program Files\Eclipse Adoptium\jdk-17.0.19.10-hotspot\bin\javac.exe'
if (-not (Test-Path $javac)) {
    Write-Error "javac not found at $javac"
    exit 1
}
$args = @('-d','out') + $files
& $javac @args
