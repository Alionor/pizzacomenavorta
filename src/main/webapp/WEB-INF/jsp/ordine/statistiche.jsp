<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>

    <title>Visualizza Statistiche</title>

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
                    <div class='card-header d-flex flex-row justify-content-between align-items-center'
                         style="background-color: navajowhite">
                        <h5>Statistiche</h5>
                        <a href="${pageContext.request.contextPath}/home" class='btn btn-outline-secondary'>
                            Torna alla home
                        </a>
                    </div>


                    <div class='card-body p-4' style="background-color: floralwhite">

                        <form method="get" action="${pageContext.request.contextPath}/ordine/statistiche"
                              novalidate="novalidate" class="d-flex flex-row justify-content-between">
                            <fmt:formatDate pattern="yyyy-MM-dd" value="${dataInizio}" var="parsedDate"/>
                            <div class="col-md-4 me-2">
                                <label for="dataInizio" class="form-label">Data di partenza <span
                                        class="text-danger"></span></label>
                                <input class="form-control ${status.error ? 'is-invalid' : ''}" id="dataInizio"
                                       type="date" placeholder="dd/MM/yy"
                                       title="formato : gg/mm/aaaa" name="dataInizio"
                                       value="${parsedDate}">
                                <form:errors path="dataInizio" cssClass="error_field"/>
                            </div>
                            <fmt:formatDate pattern="yyyy-MM-dd" value="${dataFine}" var="parsedDate"/>
                            <div class="col-md-4">
                                <label for="dataFine" class="form-label">Data di fine <span
                                        class="text-danger"></span></label>
                                <input class="form-control ${status.error ? 'is-invalid' : ''}" id="dataInizio"
                                       type="date" placeholder="dd/MM/yy"
                                       title="formato : gg/mm/aaaa" name="dataFine"
                                       value="${parsedDate}">
                                <form:errors path="dataFine" cssClass="error_field"/>
                            </div>
                            <div class="align-self-end ">
                                <button type="submit" name="submit" value="submit" id="submit"
                                        class="btn btn-primary" style="background-color: #ff4500">Conferma
                                </button>
                            </div>
                        </form>


                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Ricavo totale:</dt>
                            <dd class="col-sm-8">${show_statistiche_attr.ricaviTotali}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Costo totale:</dt>
                            <dd class="col-sm-8">${show_statistiche_attr.costiTotali}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Numero ordini:</dt>
                            <dd class="col-sm-8">${show_statistiche_attr.numeroOrdiniTotali}</dd>
                        </dl>

                        <dl class="row m-4">
                            <dt class="col-sm-4 text-right">Numero pizze:</dt>
                            <dd class="col-sm-8">${show_statistiche_attr.numeroPizzeTotali}</dd>
                        </dl>

                    </div>

                    <div class='table'>
                        <table class='table table-striped '>
                            <thead>
                            <tr>
                                <th style="width: 20%">Nome</th>
                                <th style="width: 20%">Cognome</th>
                                <th style="width: 27%">Indirizzo</th>
                                <th style="width: 9%">Status</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${show_statistiche_attr.clientiVirtuosi }" var="clienteItem">
                                <tr>
                                    <td>${clienteItem.nome }</td>
                                    <td>${clienteItem.cognome }</td>
                                    <td>${clienteItem.indirizzo }</td>
                                    <td>${clienteItem.attivo == true ? "Attivo" : "Disattivo" }</td>
                                        <%--<td class="d-flex justify-content-start">
                                            <a class="btn  btn-sm btn-outline-secondary me-1" style= "margin-left: 2rem" href="${pageContext.request.contextPath}/cliente/show/${clienteItem.id}" >Visualizza</a>
                                            <a class="btn  btn-sm btn-outline-primary me-1"
                                               href="${pageContext.request.contextPath}/cliente/edit/${clienteItem.id}">Modifica</a>
                                            <form action="${pageContext.request.contextPath}/cliente/delete/${clienteItem.id}" method="post" style="display:inline;">
                                                <button type="submit" class="btn btn-outline-danger btn-sm">${clienteItem.attivo == false ? "Attiva" : "Disattiva" }</button>
                                            </form>
                                        </td>--%>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>

        <div class="row mt-4">
            <div class='card shadow-sm col-md-6'>
                <div class='card-header d-flex flex-row align-items-center'
                     style="background-color: gold">
                    <h5 style="margin-left: 1rem; color: black">Clienti GOLD</h5>
                </div>
                <div class='card-body p-4' style="background-color: floralwhite">
                    <div class='table'>
                        <table class='table table-striped '>
                            <thead>
                            <tr>
                                <th style="width: 15%">N. ordini</th>
                                <th style="width: 18%">Nome</th>
                                <th style="width: 18%">Cognome</th>
                                <th style="width: 40%">Indirizzo</th>
                                <th style="width: 9%">Status</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${show_statistiche_attr.clientiGold }" var="clienteGold">
                                <tr>
                                    <td>${clienteGold.numeroOrdini }</td>
                                    <td>${clienteGold.nome }</td>
                                    <td>${clienteGold.cognome }</td>
                                    <td>${clienteGold.indirizzo }</td>
                                    <td>${clienteGold.attivo == true ? "Attivo" : "Disattivo" }</td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

            <div class='card shadow-sm col-md-6'>
                <div class='card-header d-flex flex-row align-items-center'
                     style="background-color: silver">
                    <h5 style="margin-left: 1rem; color: black">Clienti SILVER</h5>
                </div>
                <div class='card-body p-4' style="background-color: floralwhite">

                    <div class='table'>
                        <table class='table table-striped '>
                            <thead>
                            <tr>
                                <th style="width: 15%">N. ordini</th>
                                <th style="width: 18%">Nome</th>
                                <th style="width: 18%">Cognome</th>
                                <th style="width: 40%">Indirizzo</th>
                                <th style="width: 9%">Status</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${show_statistiche_attr.clientiSilver }" var="clienteSilver">
                                <tr>
                                    <td>${clienteSilver.numeroOrdini }</td>
                                    <td>${clienteSilver.nome }</td>
                                    <td>${clienteSilver.cognome }</td>
                                    <td>${clienteSilver.indirizzo }</td>
                                    <td>${clienteSilver.attivo == true ? "Attivo" : "Disattivo" }</td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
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