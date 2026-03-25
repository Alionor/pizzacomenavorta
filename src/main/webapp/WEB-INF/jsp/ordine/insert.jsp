<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!doctype html>
<html lang="it" class="h-100">
<head>

    <!-- Common imports in pages -->
    <jsp:include page="../header.jsp"/>
    <style>
        .error_field {
            color: red;
        }
        .hidden {
            display: none;
        }
    </style>
    <title>Inserisci una nuova pizza</title>

</head>
<body class="d-flex flex-column h-100">

<!-- Fixed navbar -->
<jsp:include page="../navbar.jsp"></jsp:include>


<!-- Begin page content -->
<main class="flex-shrink-0">
    <div class="container">

        <%-- se l'attributo in request ha errori --%>
        <spring:hasBindErrors name="insert_ordine_attr">
            <%-- alert errori --%>
            <div class="alert alert-danger " role="alert">
                Attenzione! Sono presenti errori di validazione
            </div>
        </spring:hasBindErrors>

        <div class="alert alert-danger alert-dismissible fade show ${errorMessage==null?'d-none':'' }" role="alert">
            ${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>

        <div class="row justify-content-center p-4">
            <div class="col-md-8 col-lg-9">
                <div class='card shadow-sm'>
                    <div class='card-header' style="background-color: navajowhite">
                        <h5 style="padding: 1rem; margin-left: 1rem;">Inserisci nuovo ordine</h5>
                    </div>
                    <div class='card-body p-4' style="background-color: floralwhite">

                        <form:form modelAttribute="insert_ordine_attr" method="post" action="save"
                                   novalidate="novalidate" class="row g-3">

                            <div class="col g-3">
                                <h6 class="col-md-12">I campi con <span class="text-danger">*</span> sono obbligatori
                                </h6>
                                <div class="col-md-10" style="margin: 2rem 0">
                                    <label for="codice" class="form-label">Codice<span
                                            class="text-danger">*</span></label>
                                    <spring:bind path="codice">
                                        <input type="text" name="codice" id="codice"
                                               class="form-control ${status.error ? 'is-invalid' : ''}"
                                               placeholder="Inserire il codice" value="${insert_ordine_attr.codice }"
                                               required>
                                    </spring:bind>
                                    <form:errors path="codice" cssClass="error_field"/>
                                </div>

                                <fmt:parseDate value="${insert_ordine_attr.dataOrdine}" pattern="yyyy-MM-dd'T'HH:mm"
                                               var="localDateToBeParsed" type="both"/>
                                <fmt:formatDate pattern="yyyy-MM-dd'T'HH:mm" value="${localDateToBeParsed}"
                                                var="parsedDate"/>
                                <div class="col-md-10" style="margin-bottom:2rem">
                                    <label for="dataOrdine" class="form-label">Data e ora ordine<span
                                            class="text-danger">*</span></label>
                                    <spring:bind path="dataOrdine">
                                        <input class="form-control ${status.error ? 'is-invalid' : ''}" id="dataOrdine"
                                               type="datetime-local" placeholder="dd/MM/yy"
                                               title="formato : gg/mm/aaaa" name="dataOrdine"
                                               value="${parsedDate}">
                                    </spring:bind>
                                    <form:errors path="dataOrdine" cssClass="error_field"/>
                                </div>

                                <div class="col-md-12">
                                    <label for="cliente.id" class="form-label">Cliente<span
                                            class="text-danger">*</span></label>
                                    <spring:bind path="cliente.id">
                                        <select class="form-select" id="cliente" name="cliente.id">
                                            <option value="" selected> - Selezionare -</option>
                                            <c:forEach items="${cliente_list_attr }" var="clienteItem">
                                                <option value="${clienteItem.id}"
                                                        data-numordini="${clienteItem.numeroOrdini}"
                                                    ${insert_ordine_attr.cliente != null && insert_ordine_attr.cliente.id == clienteItem.id ? 'selected' : ''}>${clienteItem.nome } ${clienteItem.cognome }</option>
                                            </c:forEach>
                                        </select>
                                    </spring:bind>
                                </div>
                                <div class="col-md-10" style="margin: 2rem 0">
                                    <label for="fattorino" class="form-label">Fattorino</label>
                                    <input type="text" id="fattorino"
                                           class="form-control ${status.error ? 'is-invalid' : ''}"
                                           placeholder="Inserire il fattorino">
                                </div>
                            </div>

                            <div class="col-md-8" style="margin-left: 2rem">
                                <div class="col-md-10" style="margin-bottom:2rem">
                                    <label class="form-label">Seleziona pizze<span
                                            class="text-danger">*</span></label>
                                    <c:forEach items="${pizza_list_attr}" var="pizzaItem">
                                        <div class="form-check" style="margin-bottom: 1rem">
                                            <input class="form-check-input pizza-checkbox"
                                                   type="checkbox"
                                                   name="pizzeId"
                                                   value="${pizzaItem.id}"
                                                   data-prezzo="${pizzaItem.prezzoBase}">
                                            <label class="form-check-label">
                                                <strong>${pizzaItem.descrizione}:</strong>
                                                &euro; ${String.format("%.2f", pizzaItem.prezzoBase * 1.15)}
                                                <br>${pizzaItem.ingredienti}
                                            </label>
                                        </div>
                                    </c:forEach>
                                </div>

                                <div class="col-md-6">
                                    <label for="costoTotaleOrdine" class="form-label">Costo totale dell'ordine</label>
                                    <spring:bind path="costoTotaleOrdine">
                                        <input type="number" class="form-control ${status.error ? 'is-invalid' : ''}"
                                               name="costoTotaleOrdine" id="costoTotaleOrdine"
                                               value="${insert_ordine_attr.costoTotaleOrdine}" readonly>
                                    </spring:bind>
                                    <form:errors path="costoTotaleOrdine" cssClass="error_field"/>
                                </div>
                                <span id="silver" class="hidden">
                                    Il costo totale dell'ordine viene scontato del 10% per i clienti SILVER.
                                    <br>
                                    Il totale senza sconto risulta essere <span id="totaleBase">${totaleBase}</span>.
                                </span>
                                <span id="gold" class="hidden">
                                    Il costo totale dell'ordine viene scontato del 20% per i clienti GOLD.
                                    <br>
                                    Il totale senza sconto risulta essere <span id="totaleBase">${totaleBase}</span>.
                                </span>
                            </div>

                            <div class="col-12 d-flex flex-row justify-content-end">
                                <button type="submit" name="submit" value="submit" id="submit"
                                        class="btn btn-primary" style="background-color: #ff4500">Conferma
                                </button>
                            </div>

                        </form:form>


                        <!-- end card-body -->
                    </div>
                </div>
            </div>
        </div>
    </div>


    <!-- end container -->
    </div>

</main>

<script>
    document.addEventListener("DOMContentLoaded", function () {

        const checkbox = document.querySelectorAll(".pizza-checkbox");
        const costoTotale = document.getElementById("costoTotaleOrdine");
        const totaleBaseSpan = document.getElementById("totaleBase");


        checkbox.forEach(cb => cb.addEventListener("change", silverGoldClient));


        const select = document.getElementById("cliente");
        const silver = document.getElementById("silver");
        const gold = document.getElementById("gold");

        function silverGoldClient() {
            const numeroOrdini = parseInt(select.options[select.selectedIndex].getAttribute("data-numordini"));
            let totale = 0;
            silver.classList.add("hidden");
            gold.classList.add("hidden");

            checkbox.forEach(cb => {
                if (cb.checked) {
                    totale += parseFloat(cb.dataset.prezzo);
                }
            });

            totale = totale * 1.15;

            if (numeroOrdini === 9) {
                totaleBaseSpan.innerText = totale.toFixed(2);
                silver.classList.remove("hidden");
                totale = totale - (totale * 0.1)
                costoTotale.value = totale.toFixed(2);
            } else if (numeroOrdini === 19) {
                totaleBaseSpan.innerText = totale.toFixed(2);
                gold.classList.remove("hidden");
                totale = totale - (totale * 0.2)
                costoTotale.value = totale.toFixed(2);
            }else{
                costoTotale.value = totale.toFixed(2);
            }
        }

        select.addEventListener("change", silverGoldClient)

    });
</script>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>
</body>
</html>
