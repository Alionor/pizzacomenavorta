<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Visualizza Pizza</title>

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
                        <h5>Dettagli pizza</h5>
                        <a href="${pageContext.request.contextPath}/pizza" class='btn btn-outline-secondary'>
                           Torna alla lista
                        </a>
                    </div>


                    <div class='card-body p-4' style="background-color: floralwhite">
                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Id:</dt>
                            <dd class="col-sm-8">${show_pizza_attr.id}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Descrizione:</dt>
                            <dd class="col-sm-8">${show_pizza_attr.descrizione}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Ingredienti:</dt>
                            <dd class="col-sm-8">${show_pizza_attr.ingredienti}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Data di pubblicazione:</dt>
                            <dd class="col-sm-8 align-self-end" style = "margin-bottom: 0">${show_pizza_attr.dataPubblicazione}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Prezzo base:</dt>
                            <dd class="col-sm-8">${show_pizza_attr.prezzoBase}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Stato:</dt>
                            <dd class="col-sm-8">${show_pizza_attr.attiva == true ? "Attiva" : "Disattiva"}</dd>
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