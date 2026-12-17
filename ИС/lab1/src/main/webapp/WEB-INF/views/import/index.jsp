<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Import Movies — Cinema Hub</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/style.css">
    <style>
        /* Небольшие стили специльно для таблицы истории */
        .history-table { width: 100%; border-collapse: collapse; margin-top: 16px; }
        .history-table th, .history-table td { padding: 12px; text-align: left; border-bottom: 1px solid #e5e7eb; }
        .history-table th { background-color: #f9fafb; color: #374151; font-weight: 600; }
        .badge { padding: 4px 8px; border-radius: 9999px; font-size: 0.85em; font-weight: bold; }
        .badge.success { background-color: #d1fae5; color: #065f46; }
        .badge.failed { background-color: #fee2e2; color: #991b1b; }
    </style>
</head>
<body>
    <header class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/movies" class="navbar-brand">
                <span class="logo-icon">🎬</span>
                <span>Cinema Hub</span>
            </a>
            <nav class="navbar-nav">
                <a href="${pageContext.request.contextPath}/movies" class="nav-link">Movies</a>
                <a href="${pageContext.request.contextPath}/persons" class="nav-link">Persons</a>
                <a href="${pageContext.request.contextPath}/special" class="nav-link">Special</a>
                <!-- Новая ссылка в меню -->
                <a href="${pageContext.request.contextPath}/import" class="nav-link active">Import</a>
            </nav>
            <div class="navbar-actions">
                <c:if test="${not empty currentUsername}">
                    <div class="user-info">
                        Пользователь: <strong class="username">${currentUsername}</strong>
                        Статус:
                        <span class="badge ${currentUserRole == 'ADMIN' ? 'badge-admin' : 'badge-user'}">
                            ${currentUserRole}
                        </span>
                    </div>
                </c:if>
                <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary btn-sm">Log out</a>
            </div>
        </div>
    </header>

    <main class="main-container">
        <div class="page-header">
            <h1 class="page-title">Mass Import (XML)</h1>
        </div>

        <!-- Уведомления об успехе или ошибке -->
        <c:if test="${not empty error}">
            <div class="alert-error" style="margin-bottom: 20px; padding: 12px; background: #fee2e2; color: #b91c1c; border-radius: 6px;">
                <strong>Ошибка:</strong> ${error}
            </div>
        </c:if>
        <c:if test="${not empty success}">
            <div style="margin-bottom: 20px; padding: 12px; background: #d1fae5; color: #047857; border-radius: 6px;">
                <strong>Успех:</strong> ${success}
            </div>
        </c:if>

        <div class="card" style="margin-bottom: 30px;">
            <h3 style="margin-bottom: 16px; color: var(--text-main);">Upload XML File</h3>
            <!-- ВАЖНО: enctype="multipart/form-data" -->
            <form action="${pageContext.request.contextPath}/import" method="POST" enctype="multipart/form-data" style="display: flex; gap: 16px; align-items: center;">
                <input type="file" name="file" accept=".xml" required style="padding: 8px; border: 1px solid #d1d5db; border-radius: 6px; flex-grow: 1;">
                <button type="submit" class="btn btn-primary">Start Import</button>
            </form>
        </div>

        <div class="card">
            <h3 style="margin-bottom: 16px; color: var(--text-main);">Import History</h3>

            <c:choose>
                <c:when test="${empty historyList}">
                    <p style="color: #6b7280;">No imports have been performed yet.</p>
                </c:when>
                <c:otherwise>
                    <table class="history-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Date & Time</th>
                                <th>User</th>
                                <th>Status</th>
                                <th>Added Objects</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${historyList}">
                                <tr>
                                    <td>${item.id}</td>
                                    <!-- Форматируем время в удобный вид -->
                                    <td>${item.createdAt.toString().replace('T', ' ').substring(0, 19)}</td>
                                    <td><strong>${item.username}</strong></td>
                                    <td>
                                        <span class="badge ${item.status == 'SUCCESS' ? 'success' : 'failed'}">
                                            ${item.status}
                                        </span>
                                    </td>
                                    <td>
                                        <c:if test="${item.status == 'SUCCESS'}">
                                            +${item.addedCount} movies
                                        </c:if>
                                        <c:if test="${item.status != 'SUCCESS'}">
                                            —
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>
    </main>
</body>
</html>
