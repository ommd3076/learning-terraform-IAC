pipeline {
    agent any

    stages {
        stage('checkout') {
            steps {
                checkout scm
            }
        }

        stage('build') {
            steps {
                echo 'compiling java code'
                script {
                    if (isUnix()) {
                        sh 'mkdir -p build && javac -d build App.java AppTest.java'
                    } else {
                        bat '(if not exist build mkdir build) && javac -d build App.java AppTest.java'
                    }
                }
            }
        }

        stage('test') {
            steps {
                echo 'executing automated tests'
                script {
                    if (isUnix()) {
                        sh 'java -cp build AppTest'
                    } else {
                        bat 'java -cp build AppTest'
                    }
                }
            }
        }

        stage('run application') {
            steps {
                echo 'running java application'
                script {
                    if (isUnix()) {
                        sh 'java -cp build App'
                    } else {
                        bat 'java -cp build App'
                    }
                }
            }
        }
    }

    post {
        always {
            script {
                if (isUnix()) {
                    sh 'rm -rf build'
                } else {
                    bat 'if exist build rmdir /s /q build'
                }
            }
        }
        success {
            echo 'pipeline completed successfully'
        }
        failure {
            echo 'pipeline failed'
        }
    }
}
