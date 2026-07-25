pipeline {
    agent any

    environment {
        REPO_URL = 'https://github.com/kartikey180785/DevOps'
        BUILD_NUMBER = "${env.BUILD_NUMBER}"
        DOCKER_IMAGE = "devops-webapp:${BUILD_NUMBER}"
        DOCKER_REGISTRY = "kartikey180785"
        MAVEN_HOME = 'C:\\Program Files\\apache-maven-3.9.16'
        PATH = "${MAVEN_HOME}\\bin;${PATH}"
    }

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                echo '========== Checking out code =========='
                checkout scm
                echo "Repository cloned successfully"
            }
        }

        stage('Build') {
            steps {
                echo '========== Building Maven project =========='
                script {
                    if (isUnix()) {
                        sh 'mvn clean package -DskipTests'
                        sh 'ls -lh target/devops-webapp.war'
                    } else {
                        bat '"C:\\Program Files\\apache-maven-3.9.16\\bin\\mvn" clean package -DskipTests'
                        bat 'dir target\\devops-webapp.war'
                    }
                }
                echo "Build completed successfully"
            }
        }

        stage('Unit Tests') {
            steps {
                echo '========== Running Unit Tests =========='
                script {
                    if (isUnix()) {
                        sh 'mvn test'
                    } else {
                        bat '"C:\\Program Files\\apache-maven-3.9.16\\bin\\mvn" test'
                    }
                }
                junit 'target/surefire-reports/*.xml'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo '========== Building Docker Image =========='
                script {
                    if (isUnix()) {
                        sh 'docker build -t ${DOCKER_IMAGE} .'
                        sh 'docker images | grep devops-webapp'
                    } else {
                        bat 'docker build -t %DOCKER_IMAGE% .'
                        bat 'docker images | find "devops-webapp"'
                    }
                }
            }
        }

        stage('Deploy with Docker Compose') {
            steps {
                echo '========== Deploying with Docker Compose =========='
                script {
                    if (isUnix()) {
                        sh 'docker-compose down || true'
                        sh 'docker-compose up -d'
                        sh 'sleep 10'
                        sh 'docker-compose ps'
                    } else {
                        bat 'docker-compose down 2>nul || exit /b 0'
                        bat 'docker-compose up -d'
                        bat 'timeout /t 10 /nobreak'
                        bat 'docker-compose ps'
                    }
                }
            }
        }

        stage('Health Check') {
            steps {
                echo '========== Performing Health Check =========='
                script {
                    if (isUnix()) {
                        retry(5) {
                            sh 'curl -f http://localhost:8080 || exit 1'
                        }
                    } else {
                        retry(5) {
                            bat '''
                                @echo off
                                powershell -Command "try { $response = Invoke-WebRequest -Uri http://localhost:8080 -UseBasicParsing; if ($response.StatusCode -eq 200) { exit /b 0 } else { exit /b 1 } } catch { exit /b 1 }"
                            '''
                        }
                    }
                }
                echo "Application is healthy and running"
            }
        }
    }

    post {
        success {
            echo '========== Pipeline Execution Successful =========='
            echo "Application deployed successfully!"
            echo "Access the application at: http://localhost:8080"
        }
        failure {
            echo '========== Pipeline Execution Failed =========='
            echo "Build or deployment failed. Check logs above."
            script {
                if (isUnix()) {
                    sh 'docker-compose logs || true'
                } else {
                    bat 'docker-compose logs 2>nul || exit /b 0'
                }
            }
        }
        always {
            echo '========== Cleaning workspace =========='
            cleanWs()
        }
    }
}
