package com.devops.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/")
public class WelcomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String html = """<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>DevOps Learning</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .container {
            text-align: center;
            background: white;
            padding: 60px 40px;
            border-radius: 10px;
            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
            max-width: 600px;
            animation: slideIn 0.6s ease-out;
        }

        @keyframes slideIn {
            from {
                opacity: 0;
                transform: translateY(-30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        h1 {
            color: #667eea;
            font-size: 2.5em;
            margin-bottom: 20px;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1);
        }

        .subtitle {
            color: #666;
            font-size: 1.2em;
            margin-bottom: 30px;
            font-weight: 500;
        }

        .info-box {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 8px;
            margin: 20px 0;
            border-left: 4px solid #667eea;
        }

        .info-box p {
            color: #333;
            margin: 8px 0;
            font-size: 1em;
        }

        .tech-stack {
            display: flex;
            justify-content: center;
            gap: 15px;
            margin: 30px 0;
            flex-wrap: wrap;
        }

        .tech-badge {
            background: #667eea;
            color: white;
            padding: 8px 15px;
            border-radius: 20px;
            font-size: 0.9em;
            font-weight: 600;
        }

        .timestamp {
            color: #999;
            font-size: 0.85em;
            margin-top: 20px;
            font-style: italic;
        }

        .success-icon {
            font-size: 3em;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="success-icon">🚀</div>
        <h1>Welcome to DevOps Learning</h1>
        <p class="subtitle">Your Java Web Application is Running Successfully!</p>
        
        <div class="info-box">
            <p><strong>Application Status:</strong> ✅ Healthy</p>
            <p><strong>Server:</strong> Apache Tomcat</p>
            <p><strong>Framework:</strong> Java Servlet</p>
        </div>

        <div class="tech-stack">
            <span class="tech-badge">Java 11</span>
            <span class="tech-badge">Servlet API</span>
            <span class="tech-badge">Maven</span>
            <span class="tech-badge">Tomcat</span>
        </div>

        <div class="info-box">
            <p><strong>What's Next?</strong></p>
            <p>Explore containerization with Docker, orchestration with Kubernetes, and CI/CD pipelines with Jenkins or GitHub Actions!</p>
        </div>

        <p class="timestamp">""" + getCurrentDateTime() + """</p>
    </div>
</body>
</html>""";
        response.getWriter().println(html);
    }

    private String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Generated on: " + now.format(formatter);
    }
}