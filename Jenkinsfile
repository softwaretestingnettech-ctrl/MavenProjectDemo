
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing TestNG test cases'
                bat 'mvn test'
            }
        }

    }

    post {
        success {
            echo 'Build and Test Successful!'
        }

        failure {
            echo 'Build or Test Failed!'
        }

        always {
            echo 'Pipeline Execution Completed'
        }
    }
}
