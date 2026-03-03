<%@ page contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="fr">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Résultats</title>
</head>
<body>
<h2>Résultats de la soumission de test</h2>
<ul>
<%
    java.util.Enumeration names = request.getParameterNames();
    while (names.hasMoreElements()) {
        String name = (String) names.nextElement();
        String value = request.getParameter(name);
%>
    <li><strong><%= name %></strong> = <%= value %></li>
<%
    }
%>
</ul>
</body>
</html>