# DevOps Learning - Java Web Application

A sample Java web application designed to run on Apache Tomcat. This project demonstrates a simple, containerized web application suitable for DevOps learning and deployment practices.

## Features

- ✅ Simple Java Servlet-based web application
- ✅ Responsive HTML/CSS UI displaying "Welcome to DevOps Learning"
- ✅ Maven build system
- ✅ Docker containerization
- ✅ Docker Compose orchestration
- ✅ Ready for deployment on Apache Tomcat

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Docker (for containerized deployment)
- Apache Tomcat 9+ (for direct deployment)

## Project Structure

```
.
├── pom.xml                              # Maven configuration
├── src/
│   └── main/
│       ├── java/
│       │   └── com/devops/servlet/
│       │       └── WelcomeServlet.java  # Main servlet
│       └── webapp/
│           └── WEB-INF/
│               └── web.xml              # Web application descriptor
├── Dockerfile                           # Docker image configuration
├── docker-compose.yml                   # Docker Compose configuration
└── README.md                            # This file
```

## Building the Application

### 1. Clone the Repository

```bash
git clone https://github.com/kartikey180785/DevOps.git
cd DevOps
```

### 2. Build with Maven

```bash
mvn clean package
```

This will create `target/devops-webapp.war`

## Deployment Options

### Option 1: Local Tomcat Deployment

1. **Download and Install Tomcat**
   ```bash
   # On Linux/Mac
   wget https://archive.apache.org/dist/tomcat/tomcat-11/v11.0.0/bin/apache-tomcat-11.0.0.tar.gz
   tar -xzf apache-tomcat-11.0.0.tar.gz
   ```

2. **Deploy the WAR file**
   ```bash
   cp target/devops-webapp.war /path/to/tomcat/webapps/ROOT.war
   ```

3. **Start Tomcat**
   ```bash
   cd /path/to/tomcat/bin
   ./startup.sh
   ```

4. **Access the Application**
   ```
   http://localhost:8080
   ```

### Option 2: Docker Deployment

1. **Build the Docker Image**
   ```bash
   docker build -t devops-webapp:latest .
   ```

2. **Run the Container**
   ```bash
   docker run -d -p 8080:8080 --name devops-app devops-webapp:latest
   ```

3. **Access the Application**
   ```
   http://localhost:8080
   ```

### Option 3: Docker Compose Deployment

1. **Start with Docker Compose**
   ```bash
   docker-compose up -d
   ```

2. **Access the Application**
   ```
   http://localhost:8080
   ```

3. **Stop the Application**
   ```bash
   docker-compose down
   ```

## Verification

Once deployed, you should see:
- A welcome message: **"Welcome to DevOps Learning""
- Application status indicator
- Technology stack badges
- Current server timestamp

## Troubleshooting

### Application not accessible
- Check if Tomcat is running: `docker ps` (for Docker) or `ps aux | grep tomcat`
- Verify port 8080 is not in use: `lsof -i :8080`
- Check Tomcat logs: `tail -f /path/to/tomcat/logs/catalina.out`

### Build errors
- Ensure Java 11+ is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Update Maven dependencies: `mvn dependency:resolve`

### Docker issues
- Rebuild the image: `docker build --no-cache -t devops-webapp:latest .`
- Check logs: `docker logs devops-app`

## DevOps Learning Path

This application can be extended with:
1. **CI/CD Pipeline**: Jenkins, GitHub Actions, GitLab CI
2. **Container Orchestration**: Kubernetes manifests
3. **Infrastructure as Code**: Terraform, Ansible
4. **Monitoring**: Prometheus, Grafana
5. **Logging**: ELK Stack, Splunk

## License

MIT License - Feel free to use and modify!

## Support

For issues or questions, please create an issue in the repository.