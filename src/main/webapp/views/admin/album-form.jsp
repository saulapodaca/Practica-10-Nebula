<%-- 
    Document   : album-form.jsp
    Created on : 17 mar 2026, 7:13:18 p.m.
    Author     : saula
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
    <title>Mis Albums</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/assets/css/styles.css" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

</head>

<body>
    <%@include file="/WEB-INF/jsp/fragments/header.jspf" %> 
    <header class="about-header">
        <img src="${pageContext.request.contextPath}/assets/img/header2.jpg" />
        <h1>Mis Albums</h1>
    </header>

        <main class="about-main">
            <c:if test="${album==null}">
                Nuevo Album
            </c:if>
            <c:if test="${album==null}">
                Editar Album
            </c:if>
            <c:if test="${error!=null}">
                <p>${error}</p>
            </c:if>

            <form action="albums" method="post" enctype="multipart/form-data">
                <input type="hidden" name="id" value="${album.id}">
                
                <label>Titulo</label>
                <br>
                <input type="text" name="titulo" value="${album.titulo}">

                <label>Descripcion</label>
                <br>
                <textArea name="descripcion" required="true">${album.descripcion}</textArea>

                <label>Portada</label>
                <br>
                <input type="file" name="imagen" accept="image/png" required="true">

                <button type="submit">Guardar</button>
                
            </form>
                
                <a href="albums">Volver</a>
            
        </main>
</body>
    <%@include  file="/WEB-INF/jsp/fragments/footer.jspf"%>

</html>