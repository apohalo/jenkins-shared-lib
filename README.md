Jenkins Shared Library (cicd-lib)
Provides helper steps:
 - dockerBuildAndPush(imageLocalTag, dockerHubUser, dockerCredsId)
 - lintDockerfile()
 - scanDockerImage(imageLocalTag)
 - deployApp(appName, imageFullTag, appPort)
