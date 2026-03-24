<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Visualizza Ordine</title>

</head>
<body class="d-flex flex-column h-100">

<!-- Fixed navbar -->
<jsp:include page="../navbar.jsp"></jsp:include>


<!-- Begin page content -->
<main class="flex-shrink-0">
    <div class="container">

        <div class="row justify-content-center p-4">
            <div class="col-md-8 col-lg-8">
                <div class='card shadow-sm'>
                    <div class='card-header d-flex flex-row justify-content-between align-items-center' style="background-color: navajowhite">
                        <h5>Dettagli ordine</h5>
                        <a href="${pageContext.request.contextPath}/pizza" class='btn btn-outline-secondary'>
                           Torna alla lista
                        </a>
                    </div>


                    <div class='card-body p-4' style="background-color: floralwhite">
                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Id:</dt>
                            <dd class="col-sm-8">${show_ordine_attr.id}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Codice:</dt>
                            <dd class="col-sm-8">${show_ordine_attr.codice}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Data ordine:</dt>
                            <dd class="col-sm-8 align-self-end">${show_ordine_attr.dataOrdine}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Cliente:</dt>
                            <dd class="col-sm-8">${show_ordine_attr.cliente.nome} ${show_ordine_attr.cliente.cognome}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Pizze:</dt>
                            <dd class="col-sm-8">
                                <c:forEach items="${show_ordine_attr.pizze}" var="pizzaItem">
                                    ${pizzaItem.descrizione}<br>
                                </c:forEach>
                            </dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Costo totale:</dt>
                            <dd class="col-sm-8">${show_ordine_attr.costoTotaleOrdine}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Stato:</dt>
                            <dd class="col-sm-8">${show_ordine_attr.closed == true ? "Chiuso" : "Aperto"}</dd>
                        </dl>

                    </div>
                </div>
            </div>
        </div>
        <!-- end card body -->
        <!-- end card -->
    </div>


    <!-- end container -->
    </div>

</main>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>
</body>
</html>