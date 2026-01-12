<%-- 
    Document   : registro
    Created on : 28/08/2024, 10:06:08
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <title>¡Error!</title>
        <style>
            body {
                background-color: #DAF7A6 !important;
            }
            .alert {
                background: linear-gradient(135deg, #ff6f6f, #cc0000) !important;
                color: #fff !important;
                border-radius: 15px;
                padding: 20px;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3) !important; /* Add box-shadow to alert */
                display: flex;
                flex-direction: column;
                align-items: center; /* Center content horizontally */
                text-align: center; /* Center text within the alert */
                width: 700px;
            }
            .btn-dark {
                background-color: #333 !important;
                border-color: #333 !important;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.3) !important; /* Add box-shadow to button */
            }
            .btn-dark:hover {
                background-color: #555 !important;
                border-color: #555 !important;
                box-shadow: 0 6px 12px rgba(0, 0, 0, 0.3) !important; /* Slightly larger shadow on hover */
            }
            footer {
                background-color: #DAF7A6 !important; /* Match footer background with body */
                color: #333;
                padding: 20px 0; /* Padding for spacing */
                text-align: center; /* Center text in the footer */
            }
            .footer-link {
                color: #333;
                text-decoration: none;
            }
            .footer-link:hover {
                text-decoration: underline;
            }
            .text-muted {
                color: #6c757d !important; /* Ensure text-muted color is applied */
            }
        </style>
    </head>
    <body>
        <div class="container mt-5 d-flex justify-content-center">
            <div class="alert alert-danger alert-dismissible fade show shadow-lg" role="alert">
                <div class="d-flex flex-column align-items-center">
                    <a class="navbar-brand mb-3" href="#">
                        <img src="img/maki.png" alt="Logo" style="width: 115px; height: auto; border-radius: 10px;">
                    </a>
                    <div>
                        <h5 class="mb-0"><strong>¡No fue posible iniciar sesión!</strong></h5>
                        <p class="mb-0">El usuario no existe, regrese al inico de la pagina y registrese es totalmente gratis. :)</p>
                    </div>
                </div>
            </div>
        </div>
        <div class="d-flex justify-content-center mt-3">
            <a href="Controlador?accion=Principal" class="btn btn-dark btn-lg shadow-lg" role="button">
                Regresar a la página principal
            </a>
        </div>
        <footer class="text-center text-lg-start mt-5">
            <div class="container p-4">
                <div class="row">
                    <div class="col-lg-12">
                        <h5 class="text-uppercase">Contacto</h5>
                        <p>Teléfono: <a href="tel:+593978722376" class="footer-link">0978722376</a></p>
                        <p>Email: <a href="mailto:maxisrael98manzana@gmail.com" class="footer-link">maki@solutions.com</a></p>
                    </div>
                </div>
            </div>
            <div class="container p-4">
                <div class="row">
                    <div class="col-lg-12">
                        <p class="text-muted mb-0">Powered by MAKI Solutions © 2024</p>
                    </div>
                </div>
            </div>
        </footer>
        <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.3/dist/umd/popper.min.js"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    </body>
</html>
