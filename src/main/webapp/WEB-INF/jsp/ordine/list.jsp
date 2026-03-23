<%@page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Lista Ordini</title>
</head>

<body class="d-flex flex-column h-100">

<!-- Fixed navbar -->
<jsp:include page="../navbar.jsp"></jsp:include>


<!-- Begin page content -->
<main class="flex-shrink-0">
    <div class="container">

        <div class="alert alert-success alert-dismissible fade show  ${successMessage==null?'d-none':'' }" role="alert">
            ${successMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
        <div class="alert alert-danger alert-dismissible fade show ${errorMessage ==null?'d-none':'' }" role="alert">
            ${errorMessage }
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>



        <div class='card'>
            <div class='card-header d-flex flex-row justify-content-between' style="background-color: navajowhite">
                <h5>Lista Ordini</h5>
                <a class="btn  btn-sm" style="background-color: #ff8011"
                   href="${pageContext.request.contextPath}/ordine${ordineItem.id}">Lista completa</a>
            </div>
            <div class='card-body p-4' style="background-color: floralwhite">

                <div class="d-flex justify-content-end mb-3">
                <a class='btn me-2' style="background-color: #ff8011" href="${pageContext.request.contextPath}/ordine/insert">Nuovo
                    ordine</a>

                <a style="background-color: #ff8011" href="${pageContext.request.contextPath }/ordine/search" class='btn'>
                    <i class='fa fa-chevron-left'></i> Cerca ordini
                </a>
                </div>
                <div class='table'>
                    <table class='table table-striped '>
                        <thead>
                        <tr>
                            <th style="width: 15%">Codice</th>
                            <th style="width: 17%">Data ordine</th>
                            <th style="width: 11%">Costo totale</th>
                            <th style="width: 20%">Cliente</th>
                            <th style="width: 8%">Status</th>
                            <th style="width: 29%">Azioni</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${ordine_list_attribute }" var="ordineItem">
                            <tr>
                                <td>${ordineItem.codice }</td>
                                <td>${ordineItem.dataOrdine}</td>
                                <td>${ordineItem.costoTotaleOrdine }</td>
                                <td>${ordineItem.cliente.nome } ${ordineItem.cliente.cognome }</td>
                                <td>${ordineItem.closed ? "Chiuso" : "Aperto" }</td>
                                <td class="d-flex justify-content-start ">
                                    <a class="btn  btn-sm btn-outline-secondary me-1" style= "margin-left: 2rem" href="${pageContext.request.contextPath}/ordine/show/${ordineItem.id}" >Visualizza</a>
                                    <a class="btn  btn-sm btn-outline-primary me-1"
                                       href="${pageContext.request.contextPath}/ordine/edit/${ordineItem.id}">Modifica</a>
                                    <form action="${pageContext.request.contextPath}/ordine/delete/${ordineItem.id}" method="post" style="display:inline;">
                                        <button type="submit" class="btn btn-outline-danger btn-sm">${ordineItem.closed == false ? "Apri" : "Chiudi" }</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>

                <!-- end card-body -->
            </div>
            <!-- end card -->
        </div>


        <!-- end container -->
    </div>

</main>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>

</body>
</html>

<script>


</script>