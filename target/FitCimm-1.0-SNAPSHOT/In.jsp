
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FIT CIMM</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body{
            overflow-x:hidden;
        }

        .sidebar{
            width:260px;
            height:100vh;
            position:fixed;
            top:56px;
            left:0;
            background:#212529;
            color:white;
        }

        .contenido{
            margin-left:260px;
            margin-top:70px;
            padding:20px;
        }

        .sidebar a{
            color:white;
            text-decoration:none;
        }

        .sidebar .nav-link{
            color:white;
        }

        .sidebar .nav-link:hover{
            background:#343a40;
        }
    </style>

</head>
<body>

<nav class="navbar navbar-dark bg-dark fixed-top">
    <div class="container-fluid">
        <span class="navbar-brand">FIT CIMM</span>
    </div>
</nav>

<div class="sidebar">

    <div class="p-3">

        <a class="nav-link" href="index.jsp">🏠 Inicio</a>

        <a class="nav-link" data-bs-toggle="collapse" href="#socios">
            👥 Socios
        </a>

        <div class="collapse" id="socios">
            <ul class="list-unstyled ms-3">
                <li><a href="registrarSocio.jsp">Registrar</a></li>
                <li><a href="listarSocios.jsp">Consultar</a></li>
                <li><a href="editarSocio.jsp">Actualizar</a></li>
            </ul>
        </div>

        <a class="nav-link" data-bs-toggle="collapse" href="#planes">
            📋 Planes
        </a>

        <div class="collapse" id="planes">
            <ul class="list-unstyled ms-3">
                <li><a href="registrarPlan.jsp">Registrar</a></li>
                <li><a href="listarPlanes.jsp">Consultar</a></li>
            </ul>
        </div>

        <a class="nav-link" data-bs-toggle="collapse" href="#membresias">
            💳 Membresías
        </a>

        <div class="collapse" id="membresias">
            <ul class="list-unstyled ms-3">
                <li><a href="registrarMembresia.jsp">Registrar</a></li>
                <li><a href="listarMembresias.jsp">Consultar</a></li>
            </ul>
        </div>

        <a class="nav-link" data-bs-toggle="collapse" href="#ingresos">
            🚪 Ingresos
        </a>

        <div class="collapse" id="ingresos">
            <ul class="list-unstyled ms-3">
                <li><a href="registrarIngreso.jsp">Registrar</a></li>
                <li><a href="historialIngresos.jsp">Historial</a></li>
            </ul>
        </div>

    </div>

</div>

<div class="contenido">

    <h2>Bienvenido a FIT CIMM</h2>
    <p>Selecciona una opción del menú lateral.</p>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>