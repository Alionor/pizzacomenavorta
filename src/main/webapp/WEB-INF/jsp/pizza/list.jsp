<%@page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Lista Pizze</title>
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
                <h5>Lista Pizze</h5>
                <a class="btn  btn-sm" style="background-color: #ff8011"
                   href="${pageContext.request.contextPath}/pizza${pizzaItem.id}">Lista completa</a>
            </div>
            <div class='card-body p-4' style="background-color: floralwhite">

                <div class="d-flex justify-content-end mb-3">
                <a class='btn me-2' style="background-color: #ff8011" href="${pageContext.request.contextPath}/pizza/insert">Nuova
                    pizza</a>

                <a style="background-color: #ff8011" href="${pageContext.request.contextPath }/pizza/search" class='btn'>
                    <i class='fa fa-chevron-left'></i> Cerca pizze
                </a>
                </div>
                <div class='table-responsive'>
                    <table class='table table-striped '>
                        <thead>
                        <tr>
                            <th style="width: 18%">Descrizione</th>
                            <th style="width: 32%">Ingredienti</th>
                            <th style="width: 5%">Prezzo</th>
                            <th style="width: 15%">Data pubblicazione</th>
                            <th style="width: 8%">Status</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${pizza_list_attribute }" var="pizzaItem">
                            <tr>
                                <td>${pizzaItem.descrizione }</td>
                                <td>${pizzaItem.ingredienti}</td>
                                <td>${pizzaItem.prezzoBase }</td>
                                <td>${pizzaItem.dataPubblicazione }</td>
                                <td>${pizzaItem.attiva == true ? "Attiva" : "Disattiva" }</td>
                                <td class="d-flex justify-content-start">
                                    <a class="btn  btn-sm btn-outline-secondary me-1" style= "margin-left: 2rem" href="${pageContext.request.contextPath}/pizza/show/${pizzaItem.id}" >Visualizza</a>
                                    <a class="btn  btn-sm btn-outline-primary me-1"
                                       href="${pageContext.request.contextPath}/pizza/edit/${pizzaItem.id}">Modifica</a>
                                    <form action="${pageContext.request.contextPath}/pizza/delete/${pizzaItem.id}" method="post" style="display:inline;">
                                        <button type="submit" class="btn btn-outline-danger btn-sm">${pizzaItem.attiva == false ? "Attiva" : "Disattiva" }</button>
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