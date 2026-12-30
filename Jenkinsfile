pipeline {
    agent any

    environment {
        DOCKER_EXE = 'C:\\Users\\ACER\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
        DOCKER_IMAGE = 'umashankarsingh002/git-cicd-practice'
        IMAGE_TAG = 'v2'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checkout completed'
            }
        }

        stage('Maven Build & Test') {
            steps {
                bat '''
                set "JAVA_HOME=C:\\Program Files\\Eclipse Adoptium\\jdk-21.0.13.10002-hotspot"
                set "PATH=%JAVA_HOME%\\bin;%PATH%"
                "C:\\Program Files\\Maven\\apache-maven-3.9.15\\bin\\mvn.cmd" clean package
                '''
            }
        }

        stage('Docker Build') {
            steps {
                bat '''
                "%DOCKER_EXE%" build -t %DOCKER_IMAGE%:%IMAGE_TAG% .
                '''
            }
        }

        stage('Docker Verify') {
            steps {
                bat '''
                "%DOCKER_EXE%" image inspect %DOCKER_IMAGE%:%IMAGE_TAG% >nul
                '''
            }
        }

       stage('Push to Docker Hub') {
    steps {
        withCredentials([
            string(
                credentialsId: 'dockerhub-token-test',
                variable: 'DOCKERHUB_TOKEN'
            )
        ]) {
            powershell '''
                $ErrorActionPreference = 'Stop'
                $token = $env:DOCKERHUB_TOKEN.Trim()

                # Safe diagnostic (does not print the token)
                Write-Host "Token length: $($token.Length), starts with dckr_pat_: $($token.StartsWith('dckr_pat_'))"

                $tmp = [System.IO.Path]::GetTempFileName()
                try {
                    [System.IO.File]::WriteAllText(
                        $tmp,
                        $token,
                        (New-Object System.Text.UTF8Encoding($false))
                    )

                    $login = Start-Process -FilePath $env:DOCKER_EXE `
                        -ArgumentList 'login', '--username', 'umashankarsingh002', '--password-stdin' `
                        -RedirectStandardInput $tmp `
                        -NoNewWindow -Wait -PassThru

                    if ($login.ExitCode -ne 0) {
                        throw "Docker Hub login failed (exit $($login.ExitCode))"
                    }

                    $imageRef = "${env:DOCKER_IMAGE}:${env:IMAGE_TAG}"
$pushed = $false

for ($attempt = 1; $attempt -le 3; $attempt++) {
    Write-Host "Pushing $imageRef (attempt $attempt of 3)..."
    & $env:DOCKER_EXE push $imageRef
    if ($LASTEXITCODE -eq 0) {
        $pushed = $true
        break
    }
    Write-Warning "Push attempt $attempt failed (exit $LASTEXITCODE)."
    if ($attempt -lt 3) {
        Start-Sleep -Seconds 10
    }
}

if (-not $pushed) {
    throw "Docker Hub push failed after 3 attempts"
}
                } finally {
                    Remove-Item $tmp -Force -ErrorAction SilentlyContinue
                    & $env:DOCKER_EXE logout | Out-Null
                }
            '''
        }
    }
}


stage('Deploy on Windows Docker') {
    steps {
        powershell '''
            $ErrorActionPreference = 'Stop'

            $imageRef = "$env:DOCKER_IMAGE`:$env:IMAGE_TAG"

            Write-Host "Pulling latest Docker image..."
            & $env:DOCKER_EXE pull $imageRef

            if ($LASTEXITCODE -ne 0) {
                throw "Docker pull failed"
            }

            Write-Host "Stopping old application container..."

            & $env:DOCKER_EXE rm -f git-cicd-app 2>$null

            Write-Host "Starting new application container..."

            & $env:DOCKER_EXE run -d `
                --name git-cicd-app `
                --restart unless-stopped `
                -p 8081:8081 `
                $imageRef

            if ($LASTEXITCODE -ne 0) {
                throw "Container deployment failed"
            }

            Write-Host "Deployment completed successfully!"
        '''
    }
}



        stage('Archive JAR') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }
    }
}