def call(String imageName) {
    sh """
        export DOCKER_BUILDKIT=1
        docker build --cache-from ${imageName}:latest -t ${imageName}:latest .
    """
}