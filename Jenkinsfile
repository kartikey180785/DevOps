pipeline {
    agent any

    environment {
        REPO_URL = 'https://github.com/kartikey180785/DevOps'
        BUILD_NUMBER = "${env.BUILD_NUMBER}"
        TOMCAT_HOME = 'C:\\Users\\kartikey.lahim\\apache-tomcat-10.1.57'
        TOMCAT_WEBAPPS = "${TOMCAT_HOME}\\webapps"
        MAVEN_HOME = 'C:\\Program Files\\apache-maven-3.9.16'
        PATH = "${MAVEN_HOME}\\bin;${PATH}"
        JAVA_HOME = 'C:\\Program Files\\Java\\jdk-25.0.4'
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

        stage('Deploy to Tomcat') {
            steps {
                echo '========== Deploying WAR to Tomcat =========='
                script {
                    if (isUnix()) {
                        sh '''
                            # Stop Tomcat (if needed)
                            ${TOMCAT_HOME}/bin/shutdown.sh || true
                            sleep 3
                            
                            # Remove old deployment
                            rm -rf ${TOMCAT_WEBAPPS}/devops-webapp
                            rm -f ${TOMCAT_WEBAPPS}/devops-webapp.war
                            
                            # Copy new WAR
                            cp target/devops-webapp.war ${TOMCAT_WEBAPPS}/
                            
                            # Start Tomcat
                            ${TOMCAT_HOME}/bin/startup.sh
                            sleep 5
                        '''
                    } else {
                        bat '''
                            REM Remove old deployment
                            if exist "%TOMCAT_WEBAPPS%\\devops-webapp" rmdir /s /q "%TOMCAT_WEBAPPS%\\devops-webapp"
                            if exist "%TOMCAT_WEBAPPS%\\devops-webapp.war" del /q "%TOMCAT_WEBAPPS%\\devops-webapp.war"
                            
                            REM Copy new WAR
                            copy "target\\devops-webapp.war" "%TOMCAT_WEBAPPS%\\"
                            
                            echo WAR deployed to Tomcat
                            ping -n 6 127.0.0.1 >nul
                        '''
                    }
                }
                echo "Deployment to Tomcat completed"
            }
        }

        stage('Health Check') {
            steps {
                echo '========== Performing Health Check =========='
                script {
                    if (isUnix()) {
                        retry(5) {
                            sh 'curl -f http://localhost:8090/devops-webapp || exit 1'
                        }
                    } else {
                        retry(5) {
                            bat '''
                                @echo off
                                powershell -Command "try { $response = Invoke-WebRequest -Uri http://localhost:8090/devops-webapp -UseBasicParsing; if ($response.StatusCode -eq 200) { exit /b 0 } else { exit /b 1 } } catch { exit /b 1 }"
                                ping -n 3 127.0.0.1 >nul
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
            echo "Application deployed successfully to Tomcat!"
            echo "Access the application at: http://localhost:8090/devops-webapp"
        }
        failure {
            echo '========== Pipeline Execution Failed =========='
            echo "Build or deployment failed. Check logs above."
        }
        always {
            echo '========== Cleaning workspace =========='
            //cleanWs()
        }
    }
}
