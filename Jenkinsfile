
stage('Push to Docker Hub') {
    steps {
        withCredentials([
            usernamePassword(
                credentialsId: 'dockerhub-pat-v2',
                usernameVariable: 'DOCKERHUB_USER',
                passwordVariable: 'DOCKERHUB_TOKEN'
            )
        ]) {
            powershell '''
                $env:DOCKERHUB_TOKEN |
                    & $env:DOCKER_EXE login `
                    --username $env:DOCKERHUB_USER `
                    --password-stdin

                if ($LASTEXITCODE -ne 0) {
                    exit $LASTEXITCODE
                }

                & $env:DOCKER_EXE push "$env:DOCKER_IMAGE`:$env:IMAGE_TAG"

                if ($LASTEXITCODE -ne 0) {
                    exit $LASTEXITCODE
                }

                & $env:DOCKER_EXE logout
            '''
        }
    }
}
