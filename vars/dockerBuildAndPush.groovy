// Build local docker image, tag for docker hub (aigulsadykova) and push it.
// Usage: dockerBuildAndPush('nodemain:v1.0', 'dockerhub-credentials-id')
def call(String imageLocalTag, String dockerCredsId) {
  echo "Building image: ${imageLocalTag}"
  sh "docker build -t ${imageLocalTag} ."

  def remoteTag = "aigulsadykova/${imageLocalTag}"
  withCredentials([usernamePassword(credentialsId: dockerCredsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
    sh """
      echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
      docker tag ${imageLocalTag} ${remoteTag}
      docker push ${remoteTag}
    """
  }
  echo "Pushed image: ${remoteTag}"
  return remoteTag
}
