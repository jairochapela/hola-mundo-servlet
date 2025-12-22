<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Saludo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #111;
        }
        h1 {
            color: #eee;
        }
        p {
            color: gray;
        }
    </style>
</head>
<body>
    <h1>Hola <%= request.getAttribute("nombre") %>!</h1>
    <p>
        Saludos desde un servlet con JSP.
    </p>
    <p>
        <% if (request.getAttribute("color") != null && !((String)request.getAttribute("color")).isEmpty()) { %>
            Tu color favorito es el <span style='color:<%= request.getAttribute("color") %>'><%= request.getAttribute("color") %></span>
        <% } %>
    </p>
</body>
</html>