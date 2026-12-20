pipeline {
    agent any
    stages {
        stage('Checkout Code') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Kadambari-7745/MiniJenkinsProject.git'
            }
        }
        stage('Run Tests') {
            steps {
                bat 'mvn clean test'
            }
        }
    }
    post {
        always {
            echo 'Pipeline finished.'
        }
    }
}
