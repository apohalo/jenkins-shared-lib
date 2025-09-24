// Deploy image by stopping/removing only container with the exact name, then run the new container.
// Usage: deployApp('nodedev', 'aigulsadykova/nodedev:v1.0', 3001)
def call(String appName, String imageFullTag, int appPort) {
  echo "Deploying ${appName} -> ${imageFullTag} on port ${appPort}"
  sh """
    docker ps -q --filter "name=^/${appName}\$" | xargs -r docker stop
    docker ps -aq --filter "name=^/${appName}\$" | xargs -r docker rm
    docker run -d --name ${appName} --expose ${appPort} -p ${appPort}:3000 ${imageFullTag}
  """
}
