<%@page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Lista Clienti</title>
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
            <div class='card-header' style="background-color: navajowhite">
                <h5>Lista Clienti</h5>
            </div>
            <div class='card-body p-4' style="background-color: floralwhite">

                <div class="d-flex justify-content-end mb-3">
                <a class='btn me-2' style="background-color: #ff8011" href="${pageContext.request.contextPath}/cliente/insert">Nuovo
                    cliente</a>

                <a style="background-color: #ff8011" href="${pageContext.request.contextPath }/cliente/search" class='btn'>
                    <i class='fa fa-chevron-left'></i> Cerca clienti
                </a>
                </div>
                <div class='table-responsive'>
                    <table class='table table-striped '>
                        <thead>
                        <tr>
                            <th style="width: 20%">Nome</th>
                            <th style="width: 20%">Cognome</th>
                            <th style="width: 32%">Indirizzo</th>
                            <th style="width: 8%">Status</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${cliente_list_attribute }" var="clienteItem">
                            <tr>
                                <td>${clienteItem.nome }</td>
                                <td>${clienteItem.cognome }</td>
                                <td>${clienteItem.indirizzo }</td>
                                <td>${clienteItem.attivo == true ? "Attivo" : "Disattivo" }</td>
                                <td>
                                    <a class="btn  btn-sm btn-outline-secondary" href="laservletpervisualizzare">Visualizza</a>
                                    <a class="btn  btn-sm btn-outline-primary ml-2 mr-2"
                                       href="${pageContext.request.contextPath}/regista/edit/${clienteItem.id}">Modifica</a>
                                    <a class="btn btn-outline-danger btn-sm" href="laservletperdisattivare">${clienteItem.attivo == false ? "Attiva" : "Disattiva" }</a>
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