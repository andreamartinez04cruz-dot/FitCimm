<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
String error = (String) request.getAttribute("error");
if (error != null) {
%>
<script>
    alert("<%= error %>");
</script>
<%
}
%>

<%
String mensaje = (String) request.getAttribute("mensaje");
if (mensaje != null) {
%>
<script>
    alert("<%= mensaje %>");
</script>
<%
}
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Registro de Socios !</h1>
        <form action="SocioController" method="post">
            <input type="hidden" name="accion" value="registrar">
                
                <label>Documento:</label>
                <input type="text" name="documento" required><br><br>
                    
                <label>Nombres:</label>
                <input type="text" name="nombre" required><br><br><!-- comment -->
                    
                <label>Apellido:</label>
                <input type="text" name="apellido" required><br><br>
                    
                <label>Telefono:</label>
                <input type="text" name="telefono" required><br><br>
                    
                <label>Correo:</label>
                <input type="email" name="correo" required><br><br>
                    
                <label>Fecha De Nacimiento</label>
                <input type="date" name="fechanacimiento" required><br><br>
                
                <button type="submit">Guardar Socio</button>
        </form>
    </body>
</html>
