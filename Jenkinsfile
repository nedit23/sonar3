pipeline {
    agent any
    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }
    stages {
        stage('SCM Synchronization') {
            steps {
                echo 'Fetching source code from GitHub'
                checkout scm
            }
        }
        stage('Static Verification') {
            steps {
                echo 'Validating Maven project'
                sh 'mvn validate'
            }
        }
        stage('Compilation & Automated Testing') {
            steps {
                echo 'Compiling and executing JUnit tests'
                sh 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis'
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn sonar:sonar -Dsonar.host.url=http://sonarqube:9000'
                }
            }
        }
    }
    post {
        success {
            echo 'Build and SonarQube analysis completed!'
        }
        failure {
            echo 'Pipeline failed. Check Console Output.'
        }
    }
}
