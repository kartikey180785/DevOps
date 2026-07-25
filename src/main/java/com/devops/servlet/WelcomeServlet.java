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

        String html = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <title>DevOps Learning</title>\n" +
                "    <style>\n" +
                "        * {\n" +
                "            margin: 0;\n" +
                "            padding: 0;\n" +
                "            box-sizing: border-box;\n" +
                "        }\n" +
                "\n" +
                "        body {\n" +
                "            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n" +
                "            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n" +
                "            min-height: 100vh;\n" +
                "            display: flex;\n" +
                "            align-items: center;\n" +
                "            justify-content: center;\n" +
                "        }\n" +
                "\n" +
                "        .container {\n" +
                "            text-align: center;\n" +
                "            background: white;\n" +
                "            padding: 60px 40px;\n" +
                "            border-radius: 10px;\n" +
                "            box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);\n" +
                "            max-width: 600px;\n" +
                "            animation: slideIn 0.6s ease-out;\n" +
                "        }\n" +
                "\n" +
                "        @keyframes slideIn {\n" +
                "            from {\n" +
                "                opacity: 0;\n" +
                "                transform: translateY(-30px);\n" +
                "            }\n" +
                "            to {\n" +
                "                opacity: 1;\n" +
                "                transform: translateY(0);\n" +
                "            }\n" +
                "        }\n" +
                "\n" +
                "        h1 {\n" +
                "            color: #667eea;\n" +
                "            font-size: 2.5em;\n" +
                "            margin-bottom: 20px;\n" +
                "            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.1);\n" +
                "        }\n" +
                "\n" +
                "        .subtitle {\n" +
                "            color: #666;\n" +
                "            font-size: 1.2em;\n" +
                "            margin-bottom: 30px;\n" +
                "            font-weight: 500;\n" +
                "        }\n" +
                "\n" +
                "        .info-box {\n" +
                "            background: #f8f9fa;\n" +
                "            padding: 20px;\n" +
                "            border-radius: 8px;\n" +
                "            margin: 20px 0;\n" +
                "            border-left: 4px solid #667eea;\n" +
                "        }\n" +
                "\n" +
                "        .info-box p {\n" +
                "            color: #333;\n" +
                "            margin: 8px 0;\n" +
                "            font-size: 1em;\n" +
                "        }\n" +
                "\n" +
                "        .tech-stack {\n" +
                "            display: flex;\n" +
                "            justify-content: center;\n" +
                "            gap: 15px;\n" +
                "            margin: 30px 0;\n" +
                "            flex-wrap: wrap;\n" +
                "        }\n" +
                "\n" +
                "        .tech-badge {\n" +
                "            background: #667eea;\n" +
                "            color: white;\n" +
                "            padding: 8px 15px;\n" +
                "            border-radius: 20px;\n" +
                "            font-size: 0.9em;\n" +
                "            font-weight: 600;\n" +
                "        }\n" +
                "\n" +
                "        .timestamp {\n" +
                "            color: #999;\n" +
                "            font-size: 0.85em;\n" +
                "            margin-top: 20px;\n" +
                "            font-style: italic;\n" +
                "        }\n" +
                "\n" +
                "        .success-icon {\n" +
                "            font-size: 3em;\n" +
                "            margin-bottom: 20px;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"success-icon\">🚀</div>\n" +
                "        <h1>Welcome to DevOps Learning</h1>\n" +
                "        <p class=\"subtitle\">Your Java Web Application is Running Successfully!</p>\n" +
                "        \n" +
                "        <div class=\"info-box\">\n" +
                "            <p><strong>Application Status:</strong> ✅ Healthy</p>\n" +
                "            <p><strong>Server:</strong> Apache Tomcat</p>\n" +
                "            <p><strong>Framework:</strong> Java Servlet</p>\n" +
                "        </div>\n" +
                "\n" +
                "        <div class=\"tech-stack\">\n" +
                "            <span class=\"tech-badge\">Java 11</span>\n" +
                "            <span class=\"tech-badge\">Servlet API</span>\n" +
                "            <span class=\"tech-badge\">Maven</span>\n" +
                "            <span class=\"tech-badge\">Tomcat</span>\n" +
                "        </div>\n" +
                "\n" +
                "        <div class=\"info-box\">\n" +
                "            <p><strong>What's Next?</strong></p>\n" +
                "            <p>Explore containerization with Docker, orchestration with Kubernetes, and CI/CD pipelines with Jenkins or GitHub Actions!</p>\n" +
                "        </div>\n" +
                "\n" +
                "        <p class=\"timestamp\">" + getCurrentDateTime() + "</p>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>\n";

        response.getWriter().println(html);
    }

    private static String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Generated on: " + now.format(formatter);
    }
}
