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

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Student Academy - Spring &amp; Hibernate Portal</title>
                <link rel="preconnect" href="https://fonts.googleapis.com">
                <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
                <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700;800&family=JetBrains+Mono:wght@400;600&display=swap" rel="stylesheet">
                <style>
                    :root {
                        --bg-base: #090d16;
                        --bg-card: rgba(17, 24, 39, 0.75);
                        --border: rgba(255, 255, 255, 0.08);
                        --border-hover: rgba(99, 102, 241, 0.4);
                        --primary: #6366f1;
                        --primary-glow: rgba(99, 102, 241, 0.25);
                        --text: #f3f4f6;
                        --text-muted: #9ca3af;
                        --emerald: #10b981;
                        --amber: #f59e0b;
                        --amber-glow: rgba(245, 158, 11, 0.25);
                    }
                    * { margin: 0; padding: 0; box-sizing: border-box; }
                    body {
                        font-family: 'Plus Jakarta Sans', sans-serif;
                        background: radial-gradient(circle at 50% 0%, #1e1b4b 0%, var(--bg-base) 60%);
                        color: var(--text);
                        min-height: 100vh;
                        padding-bottom: 60px;
                    }
                    header {
                        border-bottom: 1px solid var(--border);
                        backdrop-filter: blur(12px);
                        background: rgba(9, 13, 22, 0.7);
                        position: sticky;
                        top: 0;
                        z-index: 40;
                    }
                    .nav-container {
                        max-width: 1200px;
                        margin: 0 auto;
                        padding: 16px 24px;
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                        flex-wrap: wrap;
                        gap: 12px;
                    }
                    .logo-group {
                        display: flex;
                        align-items: center;
                        gap: 12px;
                    }
                    .logo-icon {
                        width: 40px;
                        height: 40px;
                        border-radius: 10px;
                        background: linear-gradient(135deg, #6366f1, #a855f7);
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        font-weight: 800;
                        font-size: 20px;
                        color: #fff;
                        box-shadow: 0 0 20px var(--primary-glow);
                    }
                    .brand-name {
                        font-size: 18px;
                        font-weight: 700;
                        letter-spacing: -0.02em;
                    }
                    .brand-tag {
                        font-size: 12px;
                        color: var(--text-muted);
                        display: block;
                    }
                    .nav-actions {
                        display: flex;
                        align-items: center;
                        gap: 10px;
                    }
                    .badge-online {
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                        background: rgba(16, 185, 129, 0.1);
                        border: 1px solid rgba(16, 185, 129, 0.3);
                        color: var(--emerald);
                        padding: 6px 12px;
                        border-radius: 9999px;
                        font-size: 12px;
                        font-weight: 600;
                    }
                    .badge-admin {
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                        background: rgba(245, 158, 11, 0.15);
                        border: 1px solid rgba(245, 158, 11, 0.4);
                        color: #fbbf24;
                        padding: 6px 12px;
                        border-radius: 9999px;
                        font-size: 12px;
                        font-weight: 700;
                    }
                    .pulse-dot {
                        width: 8px;
                        height: 8px;
                        background: var(--emerald);
                        border-radius: 50%;
                        animation: pulse 2s infinite;
                    }
                    @keyframes pulse {
                        0%, 100% { opacity: 1; transform: scale(1); }
                        50% { opacity: 0.4; transform: scale(1.3); }
                    }
                    main {
                        max-width: 1200px;
                        margin: 0 auto;
                        padding: 32px 24px;
                    }
                    .hero-section {
                        text-align: center;
                        margin-bottom: 36px;
                    }
                    .hero-section h1 {
                        font-size: 38px;
                        font-weight: 800;
                        letter-spacing: -0.03em;
                        background: linear-gradient(to right, #ffffff, #c7d2fe, #a855f7);
                        -webkit-background-clip: text;
                        -webkit-text-fill-color: transparent;
                        margin-bottom: 8px;
                    }
                    .hero-section p {
                        color: var(--text-muted);
                        font-size: 16px;
                        max-width: 600px;
                        margin: 0 auto;
                    }
                    /* Stats Grid */
                    .stats-grid {
                        display: grid;
                        grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                        gap: 16px;
                        margin-bottom: 32px;
                    }
                    .stat-card {
                        background: var(--bg-card);
                        border: 1px solid var(--border);
                        border-radius: 14px;
                        padding: 20px;
                        backdrop-filter: blur(10px);
                    }
                    .stat-title {
                        font-size: 12px;
                        text-transform: uppercase;
                        letter-spacing: 0.05em;
                        color: var(--text-muted);
                        margin-bottom: 6px;
                    }
                    .stat-value {
                        font-size: 28px;
                        font-weight: 800;
                        color: #fff;
                    }
                    .stat-sub {
                        font-size: 12px;
                        color: var(--emerald);
                        margin-top: 4px;
                    }
                    /* Action Bar */
                    .action-bar {
                        display: flex;
                        flex-wrap: wrap;
                        gap: 16px;
                        align-items: center;
                        justify-content: space-between;
                        margin-bottom: 24px;
                    }
                    .search-box {
                        position: relative;
                        flex: 1;
                        min-width: 280px;
                    }
                    .search-box input {
                        width: 100%;
                        background: var(--bg-card);
                        border: 1px solid var(--border);
                        border-radius: 10px;
                        padding: 12px 16px 12px 42px;
                        color: #fff;
                        font-size: 14px;
                        outline: none;
                        transition: all 0.2s;
                    }
                    .search-box input:focus {
                        border-color: var(--primary);
                        box-shadow: 0 0 15px var(--primary-glow);
                    }
                    .search-icon {
                        position: absolute;
                        left: 14px;
                        top: 50%;
                        transform: translateY(-50%);
                        color: var(--text-muted);
                    }
                    .btn-primary {
                        background: linear-gradient(135deg, #6366f1, #8b5cf6);
                        color: #fff;
                        border: none;
                        padding: 12px 20px;
                        border-radius: 10px;
                        font-weight: 600;
                        font-size: 14px;
                        cursor: pointer;
                        display: inline-flex;
                        align-items: center;
                        gap: 8px;
                        transition: all 0.2s;
                        box-shadow: 0 4px 15px var(--primary-glow);
                    }
                    .btn-primary:hover {
                        transform: translateY(-1px);
                        box-shadow: 0 6px 20px rgba(99, 102, 241, 0.4);
                    }
                    .btn-secondary {
                        background: rgba(255, 255, 255, 0.05);
                        border: 1px solid var(--border);
                        color: var(--text);
                        padding: 10px 16px;
                        border-radius: 8px;
                        font-size: 13px;
                        font-weight: 500;
                        cursor: pointer;
                        text-decoration: none;
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                        transition: all 0.2s;
                    }
                    .btn-secondary:hover {
                        background: rgba(255, 255, 255, 0.1);
                        border-color: rgba(255, 255, 255, 0.2);
                    }
                    .btn-admin {
                        background: linear-gradient(135deg, #f59e0b, #d97706);
                        color: #fff;
                        border: none;
                        padding: 8px 16px;
                        border-radius: 8px;
                        font-size: 13px;
                        font-weight: 600;
                        cursor: pointer;
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                        box-shadow: 0 4px 12px var(--amber-glow);
                        transition: all 0.2s;
                    }
                    .btn-admin:hover {
                        transform: translateY(-1px);
                        box-shadow: 0 6px 16px rgba(245, 158, 11, 0.4);
                    }
                    /* Students Grid */
                    .students-grid {
                        display: grid;
                        grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
                        gap: 20px;
                    }
                    .student-card {
                        background: var(--bg-card);
                        border: 1px solid var(--border);
                        border-radius: 16px;
                        padding: 24px;
                        backdrop-filter: blur(10px);
                        transition: all 0.25s ease;
                        display: flex;
                        flex-direction: column;
                        justify-content: space-between;
                    }
                    .student-card:hover {
                        transform: translateY(-4px);
                        border-color: var(--border-hover);
                        box-shadow: 0 12px 30px rgba(0, 0, 0, 0.3);
                    }
                    .card-top {
                        display: flex;
                        align-items: center;
                        gap: 14px;
                        margin-bottom: 14px;
                    }
                    .avatar {
                        width: 52px;
                        height: 52px;
                        border-radius: 14px;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        font-weight: 800;
                        font-size: 18px;
                        color: #fff;
                        flex-shrink: 0;
                    }
                    .student-info h3 {
                        font-size: 17px;
                        font-weight: 700;
                        color: #fff;
                        margin-bottom: 2px;
                    }
                    .student-course {
                        font-size: 13px;
                        color: #a5b4fc;
                        font-weight: 500;
                    }
                    .meta-row {
                        display: flex;
                        align-items: center;
                        gap: 12px;
                        margin-bottom: 14px;
                        font-size: 12px;
                    }
                    .gpa-pill {
                        background: rgba(16, 185, 129, 0.12);
                        color: #34d399;
                        border: 1px solid rgba(16, 185, 129, 0.25);
                        padding: 3px 8px;
                        border-radius: 6px;
                        font-weight: 700;
                    }
                    .status-pill {
                        background: rgba(99, 102, 241, 0.12);
                        color: #a5b4fc;
                        border: 1px solid rgba(99, 102, 241, 0.25);
                        padding: 3px 8px;
                        border-radius: 6px;
                        font-weight: 600;
                    }
                    .skills-wrap {
                        display: flex;
                        flex-wrap: wrap;
                        gap: 6px;
                        margin-bottom: 18px;
                    }
                    .skill-chip {
                        background: rgba(255, 255, 255, 0.04);
                        border: 1px solid rgba(255, 255, 255, 0.07);
                        color: #cbd5e1;
                        padding: 3px 8px;
                        border-radius: 6px;
                        font-size: 11px;
                        font-family: 'JetBrains Mono', monospace;
                    }
                    .card-footer {
                        border-top: 1px solid rgba(255, 255, 255, 0.05);
                        padding-top: 14px;
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                    }
                    .email-link {
                        font-size: 12px;
                        color: var(--text-muted);
                        text-decoration: none;
                        max-width: 180px;
                        overflow: hidden;
                        text-overflow: ellipsis;
                        white-space: nowrap;
                    }
                    .email-link:hover { color: #fff; }
                    .card-actions {
                        display: flex;
                        gap: 8px;
                    }
                    .icon-btn {
                        background: none;
                        border: 1px solid transparent;
                        color: var(--text-muted);
                        padding: 6px 10px;
                        border-radius: 6px;
                        font-size: 12px;
                        cursor: pointer;
                        transition: all 0.2s;
                        text-decoration: none;
                    }
                    .icon-btn:hover {
                        color: #fff;
                        background: rgba(255, 255, 255, 0.08);
                    }
                    .icon-btn.delete:hover {
                        color: #f87171;
                        background: rgba(239, 68, 68, 0.1);
                        border-color: rgba(239, 68, 68, 0.2);
                    }
                    /* Modals */
                    .modal-overlay {
                        position: fixed;
                        top: 0; left: 0; right: 0; bottom: 0;
                        background: rgba(0, 0, 0, 0.7);
                        backdrop-filter: blur(8px);
                        display: none;
                        align-items: center;
                        justify-content: center;
                        z-index: 50;
                        padding: 20px;
                    }
                    .modal-overlay.open { display: flex; }
                    .modal-card {
                        background: #131b2e;
                        border: 1px solid rgba(255, 255, 255, 0.12);
                        border-radius: 18px;
                        padding: 28px;
                        max-width: 480px;
                        width: 100%;
                        box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
                    }
                    .modal-card h2 {
                        font-size: 20px;
                        margin-bottom: 16px;
                    }
                    .form-group {
                        margin-bottom: 14px;
                    }
                    .form-group label {
                        display: block;
                        font-size: 12px;
                        font-weight: 600;
                        color: var(--text-muted);
                        margin-bottom: 6px;
                    }
                    .form-group input, .form-group select {
                        width: 100%;
                        background: rgba(255, 255, 255, 0.04);
                        border: 1px solid var(--border);
                        border-radius: 8px;
                        padding: 10px 14px;
                        color: #fff;
                        font-size: 14px;
                        outline: none;
                    }
                    .form-group input:focus { border-color: var(--primary); }
                    .modal-actions {
                        display: flex;
                        justify-content: flex-end;
                        gap: 10px;
                        margin-top: 20px;
                    }
                    .security-notice {
                        background: rgba(245, 158, 11, 0.1);
                        border: 1px solid rgba(245, 158, 11, 0.3);
                        padding: 10px 14px;
                        border-radius: 8px;
                        font-size: 12px;
                        color: #fbbf24;
                        margin-bottom: 16px;
                    }
                    /* =========================================================
                       REST API Console & Admin Section Styles
                       ========================================================= */
                    .api-box {
                        margin-top: 48px;
                        background: var(--bg-card);
                        border: 1px solid var(--border);
                        border-radius: 16px;
                        padding: 26px;
                    }
                    .api-box-header {
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                        flex-wrap: wrap;
                        gap: 12px;
                        margin-bottom: 20px;
                    }
                    .api-tabs {
                        display: flex;
                        gap: 8px;
                    }
                    .api-tab-btn {
                        background: rgba(255, 255, 255, 0.04);
                        border: 1px solid var(--border);
                        color: var(--text-muted);
                        padding: 8px 16px;
                        border-radius: 8px;
                        cursor: pointer;
                        font-size: 13px;
                        font-weight: 600;
                        transition: all 0.2s;
                        display: inline-flex;
                        align-items: center;
                        gap: 6px;
                    }
                    .api-tab-btn:hover { color: #fff; border-color: rgba(255, 255, 255, 0.2); }
                    .api-tab-btn.active {
                        background: rgba(245, 158, 11, 0.15);
                        border-color: #f59e0b;
                        color: #fbbf24;
                    }
                    .api-tab-btn.public-tab.active {
                        background: rgba(99, 102, 241, 0.15);
                        border-color: var(--primary);
                        color: #fff;
                    }
                    .endpoints-container {
                        display: flex;
                        flex-direction: column;
                        gap: 12px;
                    }
                    .endpoint-card {
                        background: rgba(0, 0, 0, 0.4);
                        border: 1px solid var(--border);
                        border-radius: 10px;
                        padding: 14px 18px;
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                        gap: 16px;
                        flex-wrap: wrap;
                        transition: all 0.2s;
                    }
                    .endpoint-card:hover {
                        border-color: rgba(255, 255, 255, 0.16);
                        background: rgba(0, 0, 0, 0.5);
                    }
                    .endpoint-card.admin-card {
                        border-left: 3px solid #f59e0b;
                    }
                    .endpoint-left {
                        display: flex;
                        align-items: center;
                        gap: 14px;
                        flex-wrap: wrap;
                    }
                    .method-badge {
                        font-family: 'JetBrains Mono', monospace;
                        font-weight: 800;
                        font-size: 11px;
                        padding: 4px 8px;
                        border-radius: 6px;
                        letter-spacing: 0.05em;
                    }
                    .method-get { background: #0369a1; color: #e0f2fe; }
                    .method-post { background: #15803d; color: #dcfce7; }
                    .method-put { background: #b45309; color: #fef3c7; }
                    .method-delete { background: #b91c1c; color: #fee2e2; }
                    .endpoint-path {
                        font-family: 'JetBrains Mono', monospace;
                        font-size: 13px;
                        color: #f3f4f6;
                        font-weight: 600;
                    }
                    .header-pill {
                        background: rgba(245, 158, 11, 0.1);
                        border: 1px solid rgba(245, 158, 11, 0.3);
                        color: #fbbf24;
                        font-size: 11px;
                        font-family: 'JetBrains Mono', monospace;
                        padding: 2px 6px;
                        border-radius: 4px;
                    }
                    .endpoint-desc {
                        font-size: 12px;
                        color: var(--text-muted);
                        display: block;
                        margin-top: 3px;
                    }
                    .endpoint-actions {
                        display: flex;
                        align-items: center;
                        gap: 8px;
                    }
                    .test-btn {
                        background: rgba(255, 255, 255, 0.08);
                        border: 1px solid rgba(255, 255, 255, 0.16);
                        color: #fff;
                        padding: 6px 12px;
                        border-radius: 6px;
                        font-size: 12px;
                        font-weight: 600;
                        cursor: pointer;
                        display: inline-flex;
                        align-items: center;
                        gap: 5px;
                        transition: all 0.2s;
                    }
                    .test-btn:hover {
                        background: var(--primary);
                        border-color: var(--primary);
                        transform: translateY(-1px);
                    }
                    .copy-btn {
                        background: transparent;
                        border: 1px solid var(--border);
                        color: var(--text-muted);
                        padding: 6px 10px;
                        border-radius: 6px;
                        font-size: 12px;
                        cursor: pointer;
                        transition: all 0.2s;
                    }
                    .copy-btn:hover { color: #fff; border-color: rgba(255, 255, 255, 0.25); }
                    /* Terminal Response Viewer */
                    .terminal-box {
                        margin-top: 20px;
                        background: #020617;
                        border: 1px solid rgba(56, 189, 248, 0.3);
                        border-radius: 12px;
                        padding: 16px 20px;
                        display: none;
                        box-shadow: 0 10px 25px rgba(0, 0, 0, 0.5);
                    }
                    .terminal-header {
                        display: flex;
                        align-items: center;
                        justify-content: space-between;
                        margin-bottom: 10px;
                        border-bottom: 1px solid rgba(255, 255, 255, 0.06);
                        padding-bottom: 8px;
                    }
                    .terminal-title {
                        font-family: 'JetBrains Mono', monospace;
                        font-size: 12px;
                        color: #38bdf8;
                        display: flex;
                        align-items: center;
                        gap: 8px;
                    }
                    .terminal-content {
                        font-family: 'JetBrains Mono', monospace;
                        font-size: 12px;
                        color: #e2e8f0;
                        white-space: pre-wrap;
                        max-height: 260px;
                        overflow-y: auto;
                        line-height: 1.5;
                    }
                </style>
            </head>
            <body>
                <header>
                    <div class="nav-container">
                        <div class="logo-group">
                            <div class="logo-icon">&#x269B;</div>
                            <div>
                                <span class="brand-name">SkillProof Academy</span>
                                <span class="brand-tag">Spring Boot 3.3.5 &bull; Hibernate 6.5</span>
                            </div>
                        </div>
                        <div class="nav-actions">
                            <span class="badge-online">
                                <span class="pulse-dot"></span>
                                Live on Cloud
                            </span>
                            <div id="adminStatusGroup">
                                <button class="btn-admin" onclick="openLoginModal()">&#x1F512; Admin Login</button>
                            </div>
                            <a class="btn-secondary" href="/h2-console" target="_blank">&#x1F5C4; DB Console</a>
                        </div>
                    </div>
                </header>

                <main>
                    <div class="hero-section">
                        <h1>Student Talent &amp; Academic Directory</h1>
                        <p>Public read access for students &amp; visitors. Data modifications are secured by Admin Access Control.</p>
                    </div>

                    <!-- Statistics Bar -->
                    <div class="stats-grid">
                        <div class="stat-card">
                            <div class="stat-title">Total Enrolled</div>
                            <div class="stat-value" id="stat-total">10</div>
                            <div class="stat-sub">&uarr; Real-time in database</div>
                        </div>
                        <div class="stat-card">
                            <div class="stat-title">Average GPA</div>
                            <div class="stat-value" id="stat-gpa">9.45</div>
                            <div class="stat-sub">Scale: 10.0 Max</div>
                        </div>
                        <div class="stat-card">
                            <div class="stat-title">Honors Scholars</div>
                            <div class="stat-value" id="stat-honors">5</div>
                            <div class="stat-sub">GPA &ge; 9.0 / 10.0</div>
                        </div>
                        <div class="stat-card">
                            <div class="stat-title">Security Status</div>
                            <div class="stat-value" style="font-size: 20px; font-family: monospace;" id="stat-security">Protected</div>
                            <div class="stat-sub" id="stat-role">Role: Guest Viewer</div>
                        </div>
                    </div>

                    <!-- Action Bar -->
                    <div class="action-bar">
                        <div class="search-box">
                            <span class="search-icon">&#x1F50D;</span>
                            <input type="text" id="searchInput" placeholder="Search by name, major, or skills (e.g. PyTorch, AI, Java)..." oninput="filterStudents()">
                        </div>
                        <button class="btn-primary" onclick="handleNewStudentClick()">
                            <span>+</span> Add New Student
                        </button>
                    </div>

                    <!-- Students Cards Grid -->
                    <div class="students-grid" id="studentsContainer">
                        <div style="text-align: center; grid-column: 1/-1; padding: 40px; color: var(--text-muted);">
                            Loading students from Spring Boot backend...
                        </div>
                    </div>

                    <!-- =========================================================
                         REST API Endpoints Console with Dedicated Admin Section
                         ========================================================= -->
                    <div class="api-box">
                        <div class="api-box-header">
                            <div>
                                <h2 style="font-size: 18px; margin-bottom: 4px;">&#x1F517; REST API Endpoints Console</h2>
                                <p style="font-size: 13px; color: var(--text-muted); margin: 0;">Interactive test suite for Public &amp; Admin-secured endpoints.</p>
                            </div>
                            <div class="api-tabs">
                                <button class="api-tab-btn active" id="tabAdminBtn" onclick="switchApiTab('admin')">
                                    <span>&#x1F451;</span> Admin Endpoints
                                </button>
                                <button class="api-tab-btn public-tab" id="tabPublicBtn" onclick="switchApiTab('public')">
                                    <span>&#x1F310;</span> Public Endpoints
                                </button>
                            </div>
                        </div>

                        <!-- Admin Endpoints Pane -->
                        <div class="endpoints-container" id="adminEndpointsPane">
                            <!-- POST /api/auth/login -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-post">POST</span>
                                        <span class="endpoint-path">/api/auth/login</span>
                                        <span class="header-pill">Body: { username, password }</span>
                                    </div>
                                    <span class="endpoint-desc">Admin login to generate active session token (Demo: <code>admin</code> / <code>admin123</code>)</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('POST', '/api/auth/login', false, { username: 'admin', password: 'admin123' })">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('POST', '/api/auth/login', false, { username: 'admin', password: 'admin123' })">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /api/admin/system-info -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/api/admin/system-info</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Retrieve JVM memory, database status, and system diagnostic telemetry</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/api/admin/system-info', true)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/api/admin/system-info', true)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /api/admin/endpoints -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/api/admin/endpoints</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Live JSON catalog of all registered endpoints and RBAC security levels</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/api/admin/endpoints', true)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/api/admin/endpoints', true)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- POST /students -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-post">POST</span>
                                        <span class="endpoint-path">/students</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Enroll and persist a new student profile (10.0 scale GPA)</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('POST', '/students', true, { name: 'Devin Thorne', course: 'Artificial Intelligence', age: 22, gpa: 9.45, skills: 'PyTorch, Java, CUDA', status: 'Honor Roll' })">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('POST', '/students', true, { name: 'Devin Thorne', course: 'Artificial Intelligence', age: 22, gpa: 9.45, skills: 'PyTorch, Java, CUDA', status: 'Honor Roll' })">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- PUT /students/1 -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-put">PUT</span>
                                        <span class="endpoint-path">/students/1</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Update student record details and recalculate academic standing</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('PUT', '/students/1', true, { name: 'Alex Vance', course: 'Autonomous AI Systems', age: 23, gpa: 9.80, status: 'Honor Roll' })">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('PUT', '/students/1', true, { name: 'Alex Vance', course: 'Autonomous AI Systems', age: 23, gpa: 9.80, status: 'Honor Roll' })">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- DELETE /students/{id} -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-delete">DELETE</span>
                                        <span class="endpoint-path">/students/10</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Delete a student record permanently from the database</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('DELETE', '/students/10', true)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('DELETE', '/students/10', true)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- POST /api/auth/logout -->
                            <div class="endpoint-card admin-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-post">POST</span>
                                        <span class="endpoint-path">/api/auth/logout</span>
                                        <span class="header-pill">Header: X-Admin-Token</span>
                                    </div>
                                    <span class="endpoint-desc">Invalidate active admin session and revoke access</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('POST', '/api/auth/logout', true)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('POST', '/api/auth/logout', true)">&#x1F4CB; cURL</button>
                                </div>
                            </div>
                        </div>

                        <!-- Public Endpoints Pane -->
                        <div class="endpoints-container" id="publicEndpointsPane" style="display: none;">
                            <!-- GET /students -->
                            <div class="endpoint-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/students</span>
                                        <span style="font-size: 11px; color: var(--emerald); font-weight: 600;">Public Access</span>
                                    </div>
                                    <span class="endpoint-desc">Retrieve list of all registered student profiles</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/students', false)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/students', false)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /students/1 -->
                            <div class="endpoint-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/students/1</span>
                                        <span style="font-size: 11px; color: var(--emerald); font-weight: 600;">Public Access</span>
                                    </div>
                                    <span class="endpoint-desc">Fetch a single student record by their unique ID</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/students/1', false)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/students/1', false)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /students/search?query=AI -->
                            <div class="endpoint-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/students/search?query=AI</span>
                                        <span style="font-size: 11px; color: var(--emerald); font-weight: 600;">Public Access</span>
                                    </div>
                                    <span class="endpoint-desc">Multi-field search across student names, majors, and skills</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/students/search?query=AI', false)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/students/search?query=AI', false)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /students/stats -->
                            <div class="endpoint-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/students/stats</span>
                                        <span style="font-size: 11px; color: var(--emerald); font-weight: 600;">Public Access</span>
                                    </div>
                                    <span class="endpoint-desc">Live aggregate calculations (total enrollment, avg GPA, honors scholars)</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/students/stats', false)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/students/stats', false)">&#x1F4CB; cURL</button>
                                </div>
                            </div>

                            <!-- GET /health -->
                            <div class="endpoint-card">
                                <div>
                                    <div class="endpoint-left">
                                        <span class="method-badge method-get">GET</span>
                                        <span class="endpoint-path">/health</span>
                                        <span style="font-size: 11px; color: var(--emerald); font-weight: 600;">Public Access</span>
                                    </div>
                                    <span class="endpoint-desc">Cloud health probe returning framework, database, and timestamp status</span>
                                </div>
                                <div class="endpoint-actions">
                                    <button class="test-btn" onclick="executeApiTest('GET', '/health', false)">&#x26A1; Test</button>
                                    <button class="copy-btn" onclick="copyCurlCmd('GET', '/health', false)">&#x1F4CB; cURL</button>
                                </div>
                            </div>
                        </div>

                        <!-- Live Interactive Response Terminal -->
                        <div class="terminal-box" id="apiTerminalBox">
                            <div class="terminal-header">
                                <span class="terminal-title">
                                    <span>&#x25B6;</span>
                                    <span id="termUrl">HTTP Request</span>
                                </span>
                                <span style="font-size: 11px; color: #94a3b8;" id="termStatus">200 OK</span>
                            </div>
                            <div class="terminal-content" id="termOutput">{ ... }</div>
                        </div>
                    </div>
                </main>

                <!-- Admin Login Modal -->
                <div class="modal-overlay" id="loginModal">
                    <div class="modal-card">
                        <h2>&#x1F512; Admin Authentication</h2>
                        <div class="security-notice">
                            <strong>Admin Credentials Required:</strong> Sign in to create, edit, or delete student academic records.
                            <br><small style="opacity: 0.85;">Demo Admin: <code>admin</code> &bull; Password: <code>admin123</code></small>
                        </div>
                        <form id="loginForm" onsubmit="handleLogin(event)">
                            <div class="form-group">
                                <label>Username</label>
                                <input type="text" id="adminUsername" value="admin" required>
                            </div>
                            <div class="form-group">
                                <label>Password</label>
                                <input type="password" id="adminPassword" value="admin123" required>
                            </div>
                            <div id="loginError" style="color: #f87171; font-size: 13px; margin-bottom: 12px; display: none;"></div>
                            <div class="modal-actions">
                                <button type="button" class="btn-secondary" onclick="closeLoginModal()">Cancel</button>
                                <button type="submit" class="btn-admin">&#x2714; Sign In as Admin</button>
                            </div>
                        </form>
                    </div>
                </div>

                <!-- Add Student Modal -->
                <div class="modal-overlay" id="addModal">
                    <div class="modal-card">
                        <h2>Enroll New Student (Admin)</h2>
                        <form id="studentForm" onsubmit="submitStudent(event)">
                            <div class="form-group">
                                <label>Full Name</label>
                                <input type="text" id="name" required placeholder="e.g. Samantha Wu">
                            </div>
                            <div class="form-group">
                                <label>Major / Course</label>
                                <input type="text" id="course" required placeholder="e.g. Artificial Intelligence">
                            </div>
                            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 12px;">
                                <div class="form-group">
                                    <label>Age</label>
                                    <input type="number" id="age" value="22" min="16" max="99" required>
                                </div>
                                <div class="form-group">
                                    <label>GPA (out of 10.0)</label>
                                    <input type="number" step="0.01" id="gpa" value="9.20" min="0" max="10.0" required>
                                </div>
                            </div>
                            <div class="form-group">
                                <label>Skills (comma-separated)</label>
                                <input type="text" id="skills" placeholder="e.g. Java, Spring Boot, React, AWS">
                            </div>
                            <div class="form-group">
                                <label>Academic Status</label>
                                <select id="status">
                                    <option value="Active">Active</option>
                                    <option value="Honor Roll">Honor Roll</option>
                                    <option value="Research Fellow">Research Fellow</option>
                                    <option value="Interning">Interning</option>
                                    <option value="Graduated">Graduated</option>
                                </select>
                            </div>
                            <div class="modal-actions">
                                <button type="button" class="btn-secondary" onclick="closeModal()">Cancel</button>
                                <button type="submit" class="btn-primary">Save to Database</button>
                            </div>
                        </form>
                    </div>
                </div>

                <script>
                    let allStudents = [];
                    let adminToken = localStorage.getItem('adminToken') || '';
                    let adminUser = localStorage.getItem('adminUser') || '';

                    function updateAdminUI() {
                        const adminGroup = document.getElementById('adminStatusGroup');
                        const statRole = document.getElementById('stat-role');
                        const statSecurity = document.getElementById('stat-security');

                        if (adminToken) {
                            adminGroup.innerHTML = `
                                <span class="badge-admin">&#x1F451; Admin: ${escapeHtml(adminUser || 'Admin')}</span>
                                <button class="btn-secondary" onclick="handleLogout()" style="padding: 6px 12px; font-size: 12px;">Logout</button>
                            `;
                            statRole.textContent = 'Role: Administrator';
                            statRole.style.color = '#fbbf24';
                            statSecurity.textContent = 'Admin Unlocked';
                            statSecurity.style.color = '#34d399';
                        } else {
                            adminGroup.innerHTML = `
                                <button class="btn-admin" onclick="openLoginModal()">&#x1F512; Admin Login</button>
                            `;
                            statRole.textContent = 'Role: Guest Viewer';
                            statRole.style.color = 'var(--emerald)';
                            statSecurity.textContent = 'Protected';
                            statSecurity.style.color = '#fff';
                        }
                    }

                    function switchApiTab(tab) {
                        const adminBtn = document.getElementById('tabAdminBtn');
                        const publicBtn = document.getElementById('tabPublicBtn');
                        const adminPane = document.getElementById('adminEndpointsPane');
                        const publicPane = document.getElementById('publicEndpointsPane');

                        if (tab === 'admin') {
                            adminBtn.classList.add('active');
                            publicBtn.classList.remove('active');
                            adminPane.style.display = 'flex';
                            publicPane.style.display = 'none';
                        } else {
                            publicBtn.classList.add('active');
                            adminBtn.classList.remove('active');
                            publicPane.style.display = 'flex';
                            adminPane.style.display = 'none';
                        }
                    }

                    async function executeApiTest(method, url, requiresAdmin, bodyPayload) {
                        if (requiresAdmin && !adminToken) {
                            alert('Admin access required. Please sign in as Admin to test this endpoint.');
                            openLoginModal();
                            return;
                        }

                        const terminal = document.getElementById('apiTerminalBox');
                        const termUrl = document.getElementById('termUrl');
                        const termStatus = document.getElementById('termStatus');
                        const termOutput = document.getElementById('termOutput');

                        terminal.style.display = 'block';
                        termUrl.textContent = `${method} ${url}`;
                        termStatus.textContent = 'Executing...';
                        termOutput.textContent = 'Sending HTTP request to Spring Boot backend...';

                        const startTime = performance.now();
                        const headers = { 'Content-Type': 'application/json' };
                        if (requiresAdmin && adminToken) {
                            headers['X-Admin-Token'] = adminToken;
                        }

                        const options = { method, headers };
                        if (bodyPayload && (method === 'POST' || method === 'PUT')) {
                            options.body = JSON.stringify(bodyPayload);
                        }

                        try {
                            const res = await fetch(url, options);
                            const duration = Math.round(performance.now() - startTime);
                            const statusColor = res.ok ? '#34d399' : '#f87171';
                            termStatus.innerHTML = `<span style="color: ${statusColor};">${res.status} ${res.statusText}</span> (${duration}ms)`;

                            let data;
                            const text = await res.text();
                            try {
                                data = JSON.parse(text);
                                termOutput.textContent = JSON.stringify(data, null, 2);
                            } catch (e) {
                                termOutput.textContent = text || '(Empty Response Body)';
                            }

                            if (method === 'POST' && url === '/api/auth/login' && data && data.token) {
                                adminToken = data.token;
                                adminUser = data.fullName || data.username;
                                localStorage.setItem('adminToken', adminToken);
                                localStorage.setItem('adminUser', adminUser);
                                updateAdminUI();
                            }
                            if (method === 'POST' || method === 'PUT' || method === 'DELETE') {
                                loadStudents();
                            }
                        } catch (err) {
                            termStatus.innerHTML = `<span style="color: #f87171;">Failed</span>`;
                            termOutput.textContent = 'Network error executing request: ' + err.message;
                        }
                    }

                    function copyCurlCmd(method, path, requiresAdmin, bodyPayload) {
                        const baseUrl = window.location.origin;
                        let cmd = `curl -X ${method} ${baseUrl}${path}`;
                        if (requiresAdmin) {
                            cmd += ` \\\n  -H "X-Admin-Token: ${adminToken || '<YOUR_ADMIN_TOKEN>'}"`;
                        }
                        if (bodyPayload) {
                            cmd += ` \\\n  -H "Content-Type: application/json" \\\n  -d '${JSON.stringify(bodyPayload)}'`;
                        }
                        navigator.clipboard.writeText(cmd);
                        alert('cURL command copied to clipboard!');
                    }

                    function openLoginModal() {
                        document.getElementById('loginError').style.display = 'none';
                        document.getElementById('loginModal').classList.add('open');
                    }

                    function closeLoginModal() {
                        document.getElementById('loginModal').classList.remove('open');
                    }

                    async function handleLogin(e) {
                        e.preventDefault();
                        const errBox = document.getElementById('loginError');
                        errBox.style.display = 'none';

                        const username = document.getElementById('adminUsername').value;
                        const password = document.getElementById('adminPassword').value;

                        try {
                            const res = await fetch('/api/auth/login', {
                                method: 'POST',
                                headers: { 'Content-Type': 'application/json' },
                                body: JSON.stringify({ username, password })
                            });
                            const data = await res.json();
                            if (res.ok && data.token) {
                                adminToken = data.token;
                                adminUser = data.fullName || data.username;
                                localStorage.setItem('adminToken', adminToken);
                                localStorage.setItem('adminUser', adminUser);
                                updateAdminUI();
                                closeLoginModal();
                                renderStudents(allStudents);
                            } else {
                                errBox.textContent = data.message || 'Invalid username or password';
                                errBox.style.display = 'block';
                            }
                        } catch (err) {
                            errBox.textContent = 'Network error connecting to backend.';
                            errBox.style.display = 'block';
                        }
                    }

                    async function handleLogout() {
                        try {
                            await fetch('/api/auth/logout', {
                                method: 'POST',
                                headers: { 'X-Admin-Token': adminToken }
                            });
                        } catch (err) {}
                        adminToken = '';
                        adminUser = '';
                        localStorage.removeItem('adminToken');
                        localStorage.removeItem('adminUser');
                        updateAdminUI();
                        renderStudents(allStudents);
                    }

                    function handleNewStudentClick() {
                        if (!adminToken) {
                            openLoginModal();
                        } else {
                            openModal();
                        }
                    }

                    async function loadStudents() {
                        try {
                            const res = await fetch('/students');
                            allStudents = await res.json();
                            renderStudents(allStudents);
                            updateStats(allStudents);
                        } catch (err) {
                            console.error('Error fetching students:', err);
                            document.getElementById('studentsContainer').innerHTML = `
                                <div style="text-align: center; grid-column: 1/-1; padding: 40px; color: #f87171;">
                                    Failed to load students. Backend may be booting up.
                                </div>
                            `;
                        }
                    }

                    function updateStats(students) {
                        document.getElementById('stat-total').textContent = students.length;
                        if (students.length > 0) {
                            const avg = students.reduce((acc, s) => acc + (s.gpa || 0), 0) / students.length;
                            document.getElementById('stat-gpa').textContent = avg.toFixed(2);
                            const honors = students.filter(s => s.gpa >= 9.0).length;
                            document.getElementById('stat-honors').textContent = honors;
                        }
                    }

                    function renderStudents(students) {
                        const container = document.getElementById('studentsContainer');
                        if (students.length === 0) {
                            container.innerHTML = `
                                <div style="text-align: center; grid-column: 1/-1; padding: 40px; color: var(--text-muted);">
                                    No students found matching your search.
                                </div>
                            `;
                            return;
                        }

                        container.innerHTML = students.map(s => {
                            const initials = s.name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase();
                            const skillsList = (s.skills || 'Java, Spring Boot').split(',').map(sk => `<span class="skill-chip">${sk.trim()}</span>`).join('');
                            const color = s.avatarColor || '#6366f1';

                            return `
                                <div class="student-card">
                                    <div>
                                        <div class="card-top">
                                            <div class="avatar" style="background: ${color};">
                                                ${initials}
                                            </div>
                                            <div class="student-info">
                                                <h3>${escapeHtml(s.name)}</h3>
                                                <div class="student-course">${escapeHtml(s.course)}</div>
                                            </div>
                                        </div>
                                        <div class="meta-row">
                                            <span class="gpa-pill">&#x2605; ${s.gpa ? s.gpa.toFixed(2) : '9.00'} / 10 GPA</span>
                                            <span class="status-pill">${escapeHtml(s.status || 'Active')}</span>
                                            <span style="color: var(--text-muted);">${s.age} yrs</span>
                                        </div>
                                        <div class="skills-wrap">
                                            ${skillsList}
                                        </div>
                                    </div>
                                    <div class="card-footer">
                                        <a href="mailto:${s.email}" class="email-link" title="${s.email}">&#x2709; ${escapeHtml(s.email)}</a>
                                        <div class="card-actions">
                                            ${s.github ? `<a href="${s.github}" target="_blank" class="icon-btn" title="GitHub Profile">&#x1F517; GitHub</a>` : ''}
                                            ${adminToken ? `<button class="icon-btn delete" onclick="deleteStudent(${s.id})" title="Delete student (Admin)">&#x1F5D1;</button>` : `<button class="icon-btn" onclick="openLoginModal()" title="Admin login required to delete">&#x1F512;</button>`}
                                        </div>
                                    </div>
                                </div>
                            `;
                        }).join('');
                    }

                    function filterStudents() {
                        const q = document.getElementById('searchInput').value.toLowerCase().trim();
                        if (!q) {
                            renderStudents(allStudents);
                            return;
                        }
                        const filtered = allStudents.filter(s =>
                            s.name.toLowerCase().includes(q) ||
                            s.course.toLowerCase().includes(q) ||
                            (s.skills && s.skills.toLowerCase().includes(q))
                        );
                        renderStudents(filtered);
                    }

                    function openModal() {
                        document.getElementById('addModal').classList.add('open');
                    }

                    function closeModal() {
                        document.getElementById('addModal').classList.remove('open');
                    }

                    async function submitStudent(e) {
                        e.preventDefault();
                        if (!adminToken) {
                            closeModal();
                            openLoginModal();
                            return;
                        }

                        const payload = {
                            name: document.getElementById('name').value,
                            course: document.getElementById('course').value,
                            age: parseInt(document.getElementById('age').value),
                            gpa: parseFloat(document.getElementById('gpa').value),
                            skills: document.getElementById('skills').value || 'Java, Spring Boot',
                            status: document.getElementById('status').value
                        };

                        try {
                            const res = await fetch('/students', {
                                method: 'POST',
                                headers: {
                                    'Content-Type': 'application/json',
                                    'X-Admin-Token': adminToken
                                },
                                body: JSON.stringify(payload)
                            });
                            if (res.ok) {
                                closeModal();
                                document.getElementById('studentForm').reset();
                                loadStudents();
                            } else if (res.status === 401) {
                                alert('Admin session expired. Please log in again.');
                                handleLogout();
                                openLoginModal();
                            } else {
                                alert('Failed to create student');
                            }
                        } catch (err) {
                            alert('Network error submitting student');
                        }
                    }

                    async function deleteStudent(id) {
                        if (!adminToken) {
                            openLoginModal();
                            return;
                        }
                        if (!confirm('Are you sure you want to delete student #' + id + '? (Admin Action)')) return;
                        try {
                            const res = await fetch('/students/' + id, {
                                method: 'DELETE',
                                headers: { 'X-Admin-Token': adminToken }
                            });
                            if (res.ok) {
                                loadStudents();
                            } else if (res.status === 401) {
                                alert('Admin session expired. Please log in again.');
                                handleLogout();
                                openLoginModal();
                            }
                        } catch (err) {
                            alert('Error deleting student');
                        }
                    }

                    function escapeHtml(str) {
                        if (!str) return '';
                        return str.replace(/[&<>"']/g, m => ({
                            '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#039;'
                        }[m]));
                    }

                    // Initial load
                    updateAdminUI();
                    loadStudents();
                </script>
            </body>
            </html>
            """;
    }

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> health() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "UP");
        status.put("framework", "Spring Boot 3.3.5");
        status.put("orm", "Hibernate 6.5.3 (Jakarta JPA)");
        status.put("database", "H2 In-Memory Database");
        status.put("security", "Admin Token RBAC Protected");
        status.put("timestamp", System.currentTimeMillis());
        return status;
    }
}
