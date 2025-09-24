// Lint Dockerfile using hadolint (installed or via docker image)
def call() {
  echo "Linting Dockerfile..."
  def has = sh(script: 'which hadolint >/dev/null 2>&1 || echo "no"', returnStdout: true).trim()
  if (has != 'no') {
    sh 'hadolint Dockerfile'
  } else {
    // fallback to hadolint docker image
    sh 'docker run --rm -v `pwd`:/work -w /work hadolint/hadolint hadolint Dockerfile'
  }
}
