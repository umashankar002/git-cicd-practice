pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checkout completed'
            }
        }

        stage('Compile') {
            steps {
                bat '''
                if not exist build\\classes mkdir build\\classes

                "C:\\Program Files\\Eclipse Adoptium\\jdk-21.0.13.10002-hotspot\\bin\\javac.exe" -d build\\classes LoginService.java
                '''
            }
        }

        stage('Verify') {
            steps {
                bat 'dir build\\classes\\com\\practice'
            }
        }
    }
}
