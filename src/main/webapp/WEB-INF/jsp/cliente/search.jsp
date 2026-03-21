<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Ricerca</title>
</head>
<body class="d-flex flex-column h-100">

<!-- Fixed navbar -->
<jsp:include page="../navbar.jsp"></jsp:include>


<!-- Begin page content -->
<main class="flex-shrink-0">
    <div class="container">

        <div class="alert alert-danger alert-dismissible fade show ${errorMessage==null?'d-none':'' }" role="alert">
            ${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>

        <div class="row justify-content-center p-4">
            <div class="col-md-8 col-lg-8">
                <div class='card shadow-sm'>
                    <div class='card-header d-flex flex-row justify-content-between align-items-center' style="background-color: navajowhite">
                        <h5 style="padding: 1rem; margin-left: 1rem;">Ricerca clienti</h5>
                        <a class="btn" style=" margin-right: 1rem; background-color: #ff4500"
                           href="${pageContext.request.contextPath}/cliente/insert">Inserisci nuovo</a>
                    </div>
                    <div class='card-body p-4' style="background-color: floralwhite">


                        <form method="post" action="${pageContext.request.contextPath}/cliente/list" class="row g-3">


                            <div class="col-md-10">
                                <label for="nome" class="form-label">Nome</label>
                                <input type="text" name="nome" id="nome" class="form-control"
                                       placeholder="Inserire il nome">
                            </div>

                            <div class="col-md-10">
                                <label for="cognome" class="form-label">Cognome</label>
                                <input type="text" name="cognome" id="cognome" class="form-control"
                                       placeholder="Inserire il cognome">
                            </div>

                            <div class="col-md-10">
                                <label for="indirizzo" class="form-label">Indirizzo</label>
                                <input type="text" class="form-control" name="indirizzo" id="indirizzo"
                                       placeholder="Inserire l'indirizzo">
                            </div>

                            <div class="col-md-5">
                                <label for="attivo" class="form-label">Status</label>
                                <select class="form-select" id="attivo" name="attivo">
                                    <option value="" selected> - Selezionare -</option>
                                    <option value=true>Attivo</option>
                                    <option value=false>Disattivo</option>
                                </select>
                            </div>


                            <div class="col-12 d-flex flex-row justify-content-between" style="margin-top: 2rem">
                                <div>
                                <input class="btn btn-outline-secoondary border-dark" type="reset" value="Ripulisci">
                                    <a class="btn btn-outline-secoondary border-dark me-2" href="${pageContext.request.contextPath}/cliente">
                                        Torna alla lista
                                    </a>
                                </div>
                                <button type="submit" name="submit" value="submit" id="submit" class="btn btn-primary"
                                        style="background-color: #ff4500">Conferma
                                </button>
                            </div>

                        </form>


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