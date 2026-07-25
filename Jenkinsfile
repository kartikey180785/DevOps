pipeline {
    agent any

    environment {
        REPO_URL = 'https://github.com/kartikey180785/DevOps'
        BUILD_NUMBER = "${env.BUILD_NUMBER}"
        DOCKER_IMAGE = "devops-webapp:${BUILD_NUMBER}"
        DOCKER_REGISTRY = "kartikey180785"
    }

    stages {
        stage('Checkout') {
            steps {
                echo '========== Checking out code =========='
                checkout scm
                sh 'echo "Repository cloned successfully"'
            }
        }

        stage('Build') {
            steps {
                echo '========== Building Maven project =========='
                sh 'mvn clean package -DskipTests'
                sh 'echo "Build completed successfully"'
                sh 'ls -lh target/devops-webapp.war'
            }
        }

        stage('Unit Tests') {
            steps {
                echo '========== Running Unit Tests =========='
                sh 'mvn test'
                junit 'target/surefire-reports/*.xml'
            }
        }

        stage('Build Docker Image') {
            steps {
                echo '========== Building Docker Image =========='
                sh 'docker build -t ${DOCKER_IMAGE} .'
                sh 'docker images | grep devops-webapp'
            }
        }

        stage('Deploy with Docker Compose') {
            steps {
                echo '========== Deploying with Docker Compose =========='
                sh 'docker-compose down || true'
                sh 'docker-compose up -d'
                sh 'sleep 10'
                sh 'docker-compose ps'
            }
        }

        stage('Health Check') {
            steps {
                echo '========== Performing Health Check =========='
                retry(5) {
                    sh 'curl -f http://localhost:8080 || exit 1'
                }
                sh 'echo "Application is healthy and running"'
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
            sh 'docker-compose logs || true'
        }
        always {
            echo '========== Cleaning up workspace =========='
            cleanWs()
        }
    }
}
