param(
    [Parameter(Mandatory = $true)]
    [ValidateSet("enabled", "disabled")]
    [string]$Mode
)

$ErrorActionPreference = "Stop"
$url = "http://127.0.0.1:8080/demo?name=Kunal"

# Warm up the application.
1..10 | ForEach-Object {
    Invoke-WebRequest -Uri $url -UseBasicParsing | Out-Null
}

# Measure 100 identical, sequential requests.
$results = foreach ($i in 1..100) {
    $timer = [System.Diagnostics.Stopwatch]::StartNew()
    $response = Invoke-WebRequest -Uri $url -UseBasicParsing
    $timer.Stop()
    if ($response.StatusCode -ne 200) {
        throw "Unexpected HTTP status: $($response.StatusCode)"
    }

    [PSCustomObject]@{
        Request = $i
        Milliseconds = [Math]::Round($timer.Elapsed.TotalMilliseconds, 3)
    }
}

$results | Export-Csv "latency-$Mode.csv" -NoTypeInformation
$average = ($results | Measure-Object Milliseconds -Average).Average
Write-Host ("Average response time ({0}): {1:N3} ms" -f $Mode, $average)
