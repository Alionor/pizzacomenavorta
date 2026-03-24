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

	<title>Modifica Cliente</title>
</head>
<body class="d-flex flex-column h-100">

<!-- Fixed navbar -->
<jsp:include page="../navbar.jsp"></jsp:include>


<!-- Begin page content -->
<main class="flex-shrink-0">
	<div class="container">

		<%-- se l'attributo in request ha errori --%>
		<spring:hasBindErrors name="insert_cliente_attr">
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
			<div class="col-md-8 col-lg-6">
				<div class='card shadow-sm'>
					<div class='card-header' style="background-color: navajowhite">
						<h5 style="padding: 1rem; margin-left: 1rem;">Modifica cliente</h5>
					</div>
					<div class='card-body p-4' style="background-color: floralwhite">

						<form:form modelAttribute="insert_cliente_attr" method="post" action="${pageContext.request.contextPath}/cliente/update"
								   novalidate="novalidate" class="row g-3" style="gap:1rem">
							<form:hidden path="id" />

							<div class="col-md-10">
								<label for="nome" class="form-label">Nome <span class="text-danger">*</span></label>
								<spring:bind path="nome">
									<input type="text" name="nome" id="nome"
										   class="form-control ${status.error ? 'is-invalid' : ''}"
										   placeholder="Inserire il nome" value="${insert_cliente_attr.nome }"
										   required>
								</spring:bind>
								<form:errors path="nome" cssClass="error_field"/>
							</div>

							<div class="col-md-10">
								<label for="cognome" class="form-label">Cognome <span
										class="text-danger">*</span></label>
								<spring:bind path="cognome">
									<input type="text" name="cognome" id="cognome"
										   class="form-control ${status.error ? 'is-invalid' : ''}"
										   placeholder="Inserire il cognome" value="${insert_cliente_attr.cognome }"
										   required>
								</spring:bind>
								<form:errors path="cognome" cssClass="error_field"/>
							</div>

							<div class="col-md-10">
								<label for="indirizzo" class="form-label">Indirizzo <span
										class="text-danger">*</span></label>
								<spring:bind path="indirizzo">
									<input type="text" class="form-control ${status.error ? 'is-invalid' : ''}"
										   name="indirizzo" id="indirizzo" placeholder="Inserire l'indirizzo"
										   value="${insert_cliente_attr.indirizzo }" required>
								</spring:bind>
								<form:errors path="indirizzo" cssClass="error_field"/>
							</div>

							<div class="col-md-4" style="margin-bottom: 1rem">
								<label for="attivo" class="form-label">Status</label>
								<select class="form-select" id="attivo" name="attivo">
									<option value="" selected> - Selezionare -</option>
									<option value=true  ${insert_cliente_attr.attivo == 'true'?'selected':''}>Attivo</option>
									<option value=false  ${insert_cliente_attr.attivo == 'false'?'selected':''}>Disattivo</option>
								</select>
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