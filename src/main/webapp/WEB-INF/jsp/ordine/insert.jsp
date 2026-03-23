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
        <spring:hasBindErrors name="insert_pizza_attr">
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
                            <h5 style="padding: 1rem; margin-left: 1rem;">Inserisci una nuova pizza</h5>
                        </div>
                        <div class='card-body p-4' style="background-color: floralwhite">

                            <form:form modelAttribute="insert_pizza_attr" method="post" action="save"
                                       novalidate="novalidate" class="row g-3" style="gap:1rem">

                                <div class="col-md-10">
                                    <label for="descrizione" class="form-label">Descrizione <span class="text-danger">*</span></label>
                                    <spring:bind path="descrizione">
                                        <input type="text" name="descrizione" id="descrizione"
                                               class="form-control ${status.error ? 'is-invalid' : ''}"
                                               placeholder="Inserire la descrizione" value="${insert_pizza_attr.descrizione }"
                                               required>
                                    </spring:bind>
                                    <form:errors path="descrizione" cssClass="error_field"/>
                                </div>

                                <div class="col-md-10">
                                    <label for="ingredienti" class="form-label">Ingredienti <span
                                            class="text-danger">*</span></label>
                                    <spring:bind path="ingredienti">
                                        <input type="text" name="ingredienti" id="ingredienti"
                                               class="form-control ${status.error ? 'is-invalid' : ''}"
                                               placeholder="Inserire gli ingredienti" value="${insert_pizza_attr.ingredienti }"
                                               required>
                                    </spring:bind>
                                    <form:errors path="ingredienti" cssClass="error_field"/>
                                </div>

                                    <fmt:formatDate pattern="yyyy-MM-dd" value="${insert_pizza_attr.dataPubblicazione}" var="parsedDate"/>
                                    <div class="col-md-4">
                                        <label for="dataPubblicazione" class="form-label">Data di pubblicazione <span
                                                class="text-danger"></span></label>
                                        <spring:bind path="dataPubblicazione">
                                            <input class="form-control ${status.error ? 'is-invalid' : ''}" id="dataPubblicazione"
                                                   type="date" placeholder="dd/MM/yy"
                                                   title="formato : gg/mm/aaaa" name="dataPubblicazione"
                                                   value="${parsedDate}">
                                        </spring:bind>
                                        <form:errors path="dataPubblicazione" cssClass="error_field"/>
                                    </div>

                                <div class="col-md-4" style = "margin-left: 2rem">
                                    <label for="prezzoBase" class="form-label">Prezzo base <span
                                            class="text-danger">*</span></label>
                                    <spring:bind path="prezzoBase">
                                        <input type="number" class="form-control ${status.error ? 'is-invalid' : ''}"
                                               name="prezzoBase" id="prezzoBase" placeholder="Inserire il prezzo base"
                                               value="${insert_pizza_attr.prezzoBase }">
                                    </spring:bind>
                                    <form:errors path="prezzoBase" cssClass="error_field"/>
                                </div>


                                <h6 class="col-md-10">I campi con <span class="text-danger">*</span> sono obbligatori
                                </h6>

                                <div class="col-12">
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


        <!-- end container -->
    </div>

</main>

<!-- Footer -->
<jsp:include page="../footer.jsp"/>
</body>
</html>