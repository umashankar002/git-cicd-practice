
pipeline {
    agent any

    environment {
        DOCKER_EXE = 'C:\\Users\\ACER\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
        IMAGE_NAME = 'git-cicd-practice'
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
                "%DOCKER_EXE%" build -t %IMAGE_NAME%:%IMAGE_TAG% .
                '''
            }
        }

        stage('Docker Verify') {
            steps {
                bat '''
                "%DOCKER_EXE%" image inspect %IMAGE_NAME%:%IMAGE_TAG%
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
