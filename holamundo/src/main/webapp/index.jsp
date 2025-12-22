<!DOCTYPE html>
<html>
<head>
    <title>Hola Mundo JSP</title>
    <meta charset="UTF-8">
</head>
<body>
<h2>Hello World!</h2>

<form action="/holamundo/holamundo">
    <label for="nombre">Escriba su nombre:</label><br>
    <input type="text" id="nombre" name="nombre"><br><br>

    <label for="color">Seleccione su color favorito:</label><br>
    <select name="color" id="color">
        <option value="red">Rojo</option>
        <option value="green">Verde</option>
        <option value="blue">Azul</option>
        <option value="yellow">Amarillo</option>
    </select>
    <br><br>
    <input type="submit" value="Enviar">
</form>

Número aleatorio: <%= Math.random() %> 

</body>
</html>
