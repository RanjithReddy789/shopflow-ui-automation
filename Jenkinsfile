pipeline {
    agent any
    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }
    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build and UI Tests') {
            steps { sh 'mvn -B clean test' }
        }
    }
    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts allowEmptyArchive: true, artifacts: 'target/surefire-reports/**'
        }
        success { echo 'ShopFlow automation suite passed.' }
        failure { echo 'Automation build failed. Review TestNG/Surefire reports.' }
    }
}
