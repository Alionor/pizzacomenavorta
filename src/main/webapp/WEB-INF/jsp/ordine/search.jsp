<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring" %>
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
            <div class="col-md-8 col-lg-4">
                <div class='card shadow-sm'>
                    <div class='card-header d-flex flex-row justify-content-between align-items-center'
                         style="background-color: navajowhite">
                        <h5 style="padding: 1rem; margin-left: 1rem;">Ricerca ordini</h5>
                        <a class="btn" style=" margin-right: 1rem; background-color: #ff4500"
                           href="${pageContext.request.contextPath}/ordine/insert">Inserisci nuovo</a>
                    </div>
                    <div class='card-body p-4' style="background-color: floralwhite">


                        <form method="post" action="${pageContext.request.contextPath}/ordine/list" class="row g-3">

                            <div class="col-md-10" style="margin: 2rem 0">
                                <label for="codice" class="form-label">Codice</label>
                                <input type="text" name="codice" id="codice" class="form-control"
                                       placeholder="Inserire il codice">
                            </div>


                            <div class="col-md-10" style="margin-bottom:2rem">
                                <label for="dataOrdine" class="form-label">Data e ora ordine<span
                                        class="text-danger">*</span></label>
                                <input class="form-control" id="datOrdine" type="datetime-local"
                                       placeholder="dd/MM/yy HH/mm"
                                       title="formato : gg/mm/aaaa" name="datOrdine">
                            </div>

                            <div class="col-md-12">
                                <label for="cliente.id" class="form-label">Cliente</label>
                                <select class="form-select" id="cliente" name="cliente.id">
                                    <option value="" selected> - Selezionare -</option>
                                    <c:forEach items="${cliente_list_attr }" var="clienteItem">
                                        <option value="${clienteItem.id}">
                                                ${clienteItem.nome } ${clienteItem.cognome }
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>


                            <div class="col-12 d-flex flex-row justify-content-between" style="margin-top: 2rem">
                                <div>
                                    <input class="btn btn-outline-secoondary border-dark" type="reset"
                                           value="Ripulisci">
                                    <a class="btn btn-outline-secoondary border-dark me-2"
                                       href="${pageContext.request.contextPath}/ordine">
                                        Torna alla lista
                                    </a>
                                </div>
                                <button type="submit" name="submit" value="submit" id="submit" class="btn btn-primary"
                                        style="background-color: #ff4500">Conferma
                                </button>
                            </div>

                        </form>

                    </div>
                </div>
            </div>
        </div>
    </div>
</main>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>
</body>
</html>