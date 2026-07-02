pipeline {

    agent any

    tools {
        maven 'Maven'
        jdk 'JDK22'
    }

    stages {

        stage('Checkout') {

            steps {
                checkout scm
            }

        }

        stage('Clean Project') {

            steps {
                bat 'mvn clean'
            }

        }

        stage('Run Tests') {

            steps {
                bat 'mvn test'
            }

        }

    }

    post {

        always {

            junit '**/surefire-reports/*.xml'

        }

        success {

            echo 'Automation Execution Successful'

        }

        failure {

            echo 'Automation Execution Failed'

        }

    }

}