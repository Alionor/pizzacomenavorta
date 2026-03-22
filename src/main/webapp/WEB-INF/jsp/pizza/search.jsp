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
                    <div class='card-header d-flex flex-row justify-content-between align-items-center'
                         style="background-color: navajowhite">
                        <h5 style="padding: 1rem; margin-left: 1rem;">Ricerca pizze</h5>
                        <a class="btn" style=" margin-right: 1rem; background-color: #ff4500"
                           href="${pageContext.request.contextPath}/pizza/insert">Inserisci nuova</a>
                    </div>
                    <div class='card-body p-4' style="background-color: floralwhite">


                        <form method="post" action="${pageContext.request.contextPath}/pizza/list" class="col g-3">

                            <div class="col-md-10" style="margin-bottom: 1rem">
                                <label for="descrizione" class="form-label">Descrizione</label>
                                <input type="text" name="descrizione" id="descrizione" class="form-control"
                                       placeholder="Inserire la descrizione">
                            </div>

                            <div class="col-md-10" style="margin-bottom: 1rem">
                                <label for="ingredienti" class="form-label">Ingredienti</label>
                                <input type="text" name="ingredienti" id="ingredienti" class="form-control"
                                       placeholder="Inserire gli ingredienti">
                            </div>

                            <div class="col-md-6" style="margin-bottom: 1rem">
                                <label for="dataPubblicazione" class="form-label">Data di Pubblicazione</label>
                                <input class="form-control" id="dataPubblicazione" type="date" placeholder="dd/MM/yy"
                                       title="formato : gg/mm/aaaa" name="dataPubblicazione">
                            </div>

                            <div class="col-md-6" style="margin-bottom: 1rem">
                                <label for="prezzoBase" class="form-label">Prezzo base</label>
                                <input type="number" name="prezzoBase" id="prezzoBase" class="form-control"
                                       placeholder="Inserire il prezzo base">
                            </div>

                            <div class="col-md-6" style="margin-bottom: 1rem">
                                <label for="attiva" class="form-label">Status</label>
                                <select class="form-select" id="attiva" name="attiva">
                                    <option value="" selected> - Selezionare -</option>
                                    <option value=true>Attiva</option>
                                    <option value=false>Disattiva</option>
                                </select>
                            </div>


                            <div class="col-12 d-flex flex-row justify-content-between" style="margin-top: 2rem">
                                <div>
                                    <input class="btn btn-outline-secoondary border-dark" type="reset"
                                           value="Ripulisci">
                                    <a class="btn btn-outline-secoondary border-dark me-2"
                                       href="${pageContext.request.contextPath}/pizza">
                                        Torna alla lista
                                    </a>
                                </div>
                                <button type="submit" name="submit" value="submit" id="submit" class="btn btn-primary"
                                        style="background-color: #ff4500">Conferma
                                </button>
                            </div>

                        </form>
                    </div>

                    <!-- end card-body -->
                </div>
                <!-- end card -->
            </div>

        </div>
        <!-- end container -->
    </div>

</main>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>
</body>
</html>