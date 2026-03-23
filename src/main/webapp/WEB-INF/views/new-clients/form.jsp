<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><c:if test="${client.id == null}">Nouveau</c:if><c:if test="${client.id != null}">Modifier</c:if> Client - Nouveau Schéma</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-success">
        <div class="container">
            <a class="navbar-brand" href="/web">
                <i class="fas fa-water"></i> Gestion Forage
            </a>
            <div class="navbar-nav">
                <a class="nav-link" href="/web">
                    <i class="fas fa-home"></i> Accueil
                </a>
                <a class="nav-link active" href="/web/clients">
                    <i class="fas fa-users"></i> Clients
                </a>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="row">
            <div class="col-12">
                <h2>
                    <i class="fas fa-user"></i> 
                    <c:if test="${client.id == null}">Nouveau Client</c:if>
                    <c:if test="${client.id != null}">Modifier le Client</c:if>
                    <small class="text-muted">- Nouveau Schéma</small>
                </h2>
            </div>
        </div>

        <div class="row">
            <div class="col-md-6 mx-auto">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">
                            <i class="fas fa-edit"></i> Informations du Client (Schéma Simplifié)
                        </h5>
                    </div>
                    <div class="card-body">
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                <i class="fas fa-exclamation-circle"></i> ${error}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <form action="<c:if test="${client.id == null}">/web/clients</c:if><c:if test="${client.id != null}">/web/clients/update/${client.id}</c:if>" 
                              method="post">
                            
                            <div class="mb-3">
                                <label for="nom" class="form-label">
                                    <i class="fas fa-user"></i> Nom <span class="text-danger">*</span>
                                </label>
                                <input type="text" class="form-control" id="nom" name="nom" 
                                       value="${client.nom}" required maxlength="50"
                                       placeholder="Ex: Dupont">
                                <div class="form-text">Maximum 50 caractères</div>
                            </div>

                            <div class="mb-3">
                                <label for="contact" class="form-label">
                                    <i class="fas fa-phone"></i> Contact <span class="text-danger">*</span>
                                </label>
                                <input type="text" class="form-control" id="contact" name="contact" 
                                       value="${client.contact}" required maxlength="50"
                                       placeholder="Ex: 0123456789 ou email@example.com">
                                <div class="form-text">Téléphone, email ou autre contact (max 50 caractères)</div>
                            </div>

                            <div class="alert alert-info">
                                <i class="fas fa-info-circle"></i> 
                                <strong>Nouveau schéma simplifié:</strong> Seuls le nom et le contact sont requis.
                            </div>

                            <div class="d-flex justify-content-between">
                                <a href="/web/clients" class="btn btn-secondary">
                                    <i class="fas fa-arrow-left"></i> Annuler
                                </a>
                                <button type="submit" class="btn btn-success">
                                    <i class="fas fa-save"></i> 
                                    <c:if test="${client.id == null}">Créer</c:if>
                                    <c:if test="${client.id != null}">Mettre à jour</c:if>
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
