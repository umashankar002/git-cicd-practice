
stage('Push to Docker Hub') {
    steps {
        withCredentials([
            usernamePassword(
                credentialsId: 'docker-cred',
                usernameVariable: 'DOCKERHUB_USER',
                passwordVariable: 'DOCKERHUB_TOKEN'
            )
        ]) {
            echo "Docker Hub username: ${DOCKERHUB_USER}"
            echo "Docker Hub token present: ${DOCKERHUB_TOKEN ? 'YES' : 'NO'}"

            bat '''
                @echo off
                echo Logging in to Docker Hub...

                echo %DOCKERHUB_TOKEN% | "%DOCKER_EXE%" login --username "%DOCKERHUB_USER%" --password-stdin

                if errorlevel 1 exit /b 1

                echo Pushing Docker image...

                "%DOCKER_EXE%" push "%DOCKER_IMAGE%:%IMAGE_TAG%"

                if errorlevel 1 exit /b 1

                "%DOCKER_EXE%" logout
            '''
        }
    }
}
