// Scan local docker image with Trivy and archive json report
// Usage: scanDockerImage('nodedev:v1.0')
def call(String imageLocalTag) {
  echo "Scanning image ${imageLocalTag} with Trivy..."
  def outFile = "trivy-${imageLocalTag.replaceAll('[/:]','_')}.json"

  // prefer installed trivy, fallback to dockerized trivy
  def has = sh(script: 'which trivy >/dev/null 2>&1 || echo "no"', returnStdout: true).trim()
  if (has != 'no') {
    sh "trivy image --format json --output ${outFile} ${imageLocalTag} || true"
  } else {
    sh "docker run --rm -v /var/run/docker.sock:/var/run/docker.sock aquasec/trivy image --format json --output ${outFile} ${imageLocalTag} || true"
  }

  // archive report as build artifact
  archiveArtifacts artifacts: "${outFile}", allowEmptyArchive: true
}
