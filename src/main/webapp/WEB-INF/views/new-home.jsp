<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion Forage - Nouveau Schéma</title>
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
                <a class="nav-link active" href="/web">
                    <i class="fas fa-home"></i> Accueil
                </a>
                <a class="nav-link" href="/web/clients">
                    <i class="fas fa-users"></i> Clients
                </a>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <div class="row">
            <div class="col-12">
                <h1 class="text-center mb-4">
                    <i class="fas fa-tachometer-alt"></i> Tableau de Bord - Nouveau Schéma
                </h1>
                <p class="text-center text-muted">Basé sur le schéma new-data.sql simplifié</p>
            </div>
        </div>

        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i> ${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <div class="row">
            <div class="col-md-6 mb-4">
                <div class="card bg-success text-white">
                    <div class="card-body">
                        <div class="d-flex justify-content-between">
                            <div>
                                <h4 class="card-title">
                                    <i class="fas fa-users"></i> Clients
                                </h4>
                                <h2 class="mb-0">${totalClients}</h2>
                            </div>
                            <div class="align-self-center">
                                <i class="fas fa-users fa-3x opacity-75"></i>
                            </div>
                        </div>
                        <a href="/web/clients" class="btn btn-light btn-sm mt-3">
                            Voir les clients <i class="fas fa-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-6 mb-4">
                <div class="card bg-info text-white">
                    <div class="card-body">
                        <div class="d-flex justify-content-between">
                            <div>
                                <h4 class="card-title">
                                    <i class="fas fa-clipboard-list"></i> Demandes
                                </h4>
                                <h2 class="mb-0">${totalDemandes}</h2>
                            </div>
                            <div class="align-self-center">
                                <i class="fas fa-clipboard-list fa-3x opacity-75"></i>
                            </div>
                        </div>
                        <a href="#" class="btn btn-light btn-sm mt-3">
                            Voir les demandes <i class="fas fa-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-12">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">
                            <i class="fas fa-info-circle"></i> Informations sur le Nouveau Schéma
                        </h5>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-md-6">
                                <h6><i class="fas fa-database"></i> Tables Principales:</h6>
                                <ul class="list-unstyled">
                                    <li><i class="fas fa-table text-success"></i> Client (nom, contact)</li>
                                    <li><i class="fas fa-table text-info"></i> Demande (lieu, district)</li>
                                    <li><i class="fas fa-table text-warning"></i> Devis (montant_total)</li>
                                    <li><i class="fas fa-table text-danger"></i> Detail_Devis</li>
                                </ul>
                            </div>
                            <div class="col-md-6">
                                <h6><i class="fas fa-cogs"></i> Actions Rapides:</h6>
                                <div class="d-grid gap-2">
                                    <a href="/web/clients/new" class="btn btn-success">
                                        <i class="fas fa-plus"></i> Nouveau Client
                                    </a>
                                    <a href="/web/clients" class="btn btn-outline-success">
                                        <i class="fas fa-list"></i> Liste Clients
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
