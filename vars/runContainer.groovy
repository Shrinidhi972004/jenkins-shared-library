def call(String imageName) {
    sh """
        docker stop flask-demo || true
        docker rm flask-demo || true
        docker pull ${imageName}:latest
        docker run -d -p 5000:5000 --name flask-demo ${imageName}:latest
    """
}