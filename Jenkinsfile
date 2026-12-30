pipeline {
    agent any

    environment {
        DOCKER_EXE = 'C:\\Users\\ACER\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
        DOCKER_IMAGE = 'umashankarsingh002/git-cicd-practice'
        IMAGE_TAG = 'v1'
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
                $token = $env:DOCKERHUB_TOKEN.Trim()
		$bytes = [System.Text.Encoding]::UTF8.GetBytes($token)
$sha = [System.Security.Cryptography.SHA256]::Create()
$hash = [BitConverter]::ToString($sha.ComputeHash($bytes)).Replace("-", "")

Write-Output "Local token length: $($token.Length)"
Write-Output "Local token fingerprint: $hash"

                $psi = New-Object System.Diagnostics.ProcessStartInfo
                $psi.FileName = $env:DOCKER_EXE
                $psi.Arguments = "login --username umashankarsingh002 --password-stdin"
                $psi.UseShellExecute = $false
                $psi.RedirectStandardInput = $true

                $process = New-Object System.Diagnostics.Process
                $process.StartInfo = $psi

                [void]$process.Start()
                $process.StandardInput.WriteLine($token)
                $process.StandardInput.Close()
                $process.WaitForExit()

                if ($process.ExitCode -ne 0) {
                    throw "Docker Hub authentication failed"
                }

                Write-Output "Docker login successful"

                & $env:DOCKER_EXE push "$env:DOCKER_IMAGE`:$env:IMAGE_TAG"

                if ($LASTEXITCODE -ne 0) {
                    throw "Docker push failed"
                }

                & $env:DOCKER_EXE logout
            '''
        }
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