<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Visualizza Cliente</title>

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
                        <h5>Dettagli cliente</h5>
                        <a href="${pageContext.request.contextPath}/cliente" class='btn btn-outline-secondary'>
                           Torna alla lista
                        </a>
                    </div>


                    <div class='card-body p-4' style="background-color: floralwhite">
                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Id:</dt>
                            <dd class="col-sm-8">${show_cliente_attr.id}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Nome:</dt>
                            <dd class="col-sm-8">${show_cliente_attr.nome}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Cognome:</dt>
                            <dd class="col-sm-8">${show_cliente_attr.cognome}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Indirizzo:</dt>
                            <dd class="col-sm-8">${show_cliente_attr.indirizzo}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Stato:</dt>
                            <dd class="col-sm-8">${show_cliente_attr.attivo == true ? "Attivo" : "Disattivo"}</dd>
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