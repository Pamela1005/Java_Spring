package com.example.demo.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    /**
     * Root URL ("/") returning a welcoming HTML interface with direct links
     * to test the endpoints in the browser.
     */
    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Spring Boot & Hibernate API - Live</title>
                <style>
                    body {
                        font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
                        background: #0f172a;
                        color: #f8fafc;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        min-height: 100vh;
                        margin: 0;
                        padding: 20px;
                        box-sizing: border-box;
                    }
                    .card {
                        background: #1e293b;
                        border: 1px solid #334155;
                        border-radius: 16px;
                        padding: 36px;
                        max-width: 650px;
                        width: 100%;
                        box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.4);
                    }
                    .badge {
                        display: inline-block;
                        background: #10b981;
                        color: #064e3b;
                        padding: 4px 12px;
                        border-radius: 9999px;
                        font-size: 13px;
                        font-weight: 700;
                        text-transform: uppercase;
                        margin-bottom: 16px;
                    }
                    h1 {
                        margin: 0 0 8px 0;
                        font-size: 26px;
                        color: #38bdf8;
                    }
                    p {
                        color: #94a3b8;
                        margin: 0 0 24px 0;
                        line-height: 1.5;
                    }
                    .endpoints {
                        display: flex;
                        flex-direction: column;
                        gap: 12px;
                    }
                    .endpoint-item {
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                        background: #0f172a;
                        border: 1px solid #334155;
                        padding: 12px 16px;
                        border-radius: 8px;
                        text-decoration: none;
                        transition: all 0.2s ease;
                    }
                    .endpoint-item:hover {
                        border-color: #38bdf8;
                        background: #1e293b;
                    }
                    .method {
                        font-family: monospace;
                        font-weight: 700;
                        padding: 4px 8px;
                        border-radius: 4px;
                        font-size: 12px;
                    }
                    .method-get { background: #0369a1; color: #e0f2fe; }
                    .method-post { background: #15803d; color: #dcfce7; }
                    .url {
                        font-family: monospace;
                        color: #f1f5f9;
                        font-size: 14px;
                    }
                    .desc {
                        font-size: 13px;
                        color: #94a3b8;
                    }
                </style>
            </head>
            <body>
                <div class="card">
                    <span class="badge">&#x2714; Service Online</span>
                    <h1>Spring Boot &amp; Hibernate Student API</h1>
                    <p>Your application is successfully deployed and running on Render! Click on any endpoint below to inspect the live data.</p>
                    
                    <div class="endpoints">
                        <a class="endpoint-item" href="/students" target="_blank">
                            <span class="method method-get">GET</span>
                            <span class="url">/students</span>
                            <span class="desc">View all students &rarr;</span>
                        </a>
                        <a class="endpoint-item" href="/students/1" target="_blank">
                            <span class="method method-get">GET</span>
                            <span class="url">/students/1</span>
                            <span class="desc">View student by ID &rarr;</span>
                        </a>
                        <a class="endpoint-item" href="/students/search?course=Computer%20Science" target="_blank">
                            <span class="method method-get">GET</span>
                            <span class="url">/students/search?course=Computer Science</span>
                            <span class="desc">Search by course &rarr;</span>
                        </a>
                        <a class="endpoint-item" href="/health" target="_blank">
                            <span class="method method-get">GET</span>
                            <span class="url">/health</span>
                            <span class="desc">Health check JSON &rarr;</span>
                        </a>
                    </div>
                </div>
            </body>
            </html>
            """;
    }

    /**
     * Health check endpoint returning JSON status.
     */
    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> health() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("framework", "Spring Boot 3 + Hibernate 6");
        status.put("database", "H2 In-Memory (JPA)");
        status.put("timestamp", System.currentTimeMillis());
        return status;
    }
}
