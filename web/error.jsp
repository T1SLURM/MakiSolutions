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
                        <p class="mb-0">Verifique la contraseña y intentelo de nuevo.</p>
                        <%
                            Integer intentos = (Integer) session.getAttribute("usuario_intentos");
                            if (intentos != null && intentos > 0) {
                        %>
                        <p class="mb-0">Le quedan <%= intentos%> intentos restantes.</p>
                        <%
                        } else {
                        %>
                        <p class="mb-0">Su usuario ha sido bloqueado temporalmente hasta que autentique su identidad.</p>
                        <%
                            }
                        %>
                        <p class="mb-0">Si sus datos estan correctos y el error persiste contactanos para solucionar el problema de inicio de sesion</p>
                    </div>
                </div>
            </div>
        </div>
        <%
            if (intentos == 0) {
        %>
        <div class="d-flex justify-content-center mt-3">
            <a href="Controlador?accion=Principal" class="btn btn-dark btn-lg shadow-lg" data-toggle="modal" data-target="#autenticarModal" role="button">
                Autenticar
            </a>
        </div>
        <%
            }
        %>
        <div class="d-flex justify-content-center mt-3">
            <a href="Controlador?accion=Principal" class="btn btn-dark btn-lg shadow-lg" role="button">
                Regresar a la página principal
            </a>
        </div>
        <!-- Modal Autenticar -->
        <div class="modal fade" id="autenticarModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Confirma que eres tú</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form action="Controlador" autocomplete="off">
                            <%
                                Integer cli_id = (Integer) session.getAttribute("id_usuario_sesion");
                            %>
                            <input type="text" name="id" value="<%= cli_id%>" hidden>
                            <div class="form-group">
                                <label for="registerEmail">Correo Electrónico</label>
                                <input type="email" class="form-control" id="registerEmail" placeholder="Ingrese su correo" name="txtCorreo" required>
                            </div>
                            <div class="form-group">
                                <label for="registerCedula">Cédula</label>
                                <input type="text" class="form-control" id="registerCedula" placeholder="Ingrese su cédula de identidad" name="txtCedula" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <input name="accion" value="reestablecerIntentos" hidden>
                            <button type="submit" class="btn btn-success btn-block">Autenticar</button>
                            <small>Si sus datos son confirmados se restablecerán 3 intentos más para iniciar sesión, de lo contrario el error persistirá hasta validar sus datos</small>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">Cerrar</button>
                        <button type="button" class="btn btn-primary">Guardar cambios</button>
                    </div>
                </div>
            </div>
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
        <script>
            function validarCedula(cedula) {
                // Validar que la cédula tenga 10 dígitos
                if (cedula.length !== 10) {
                    return false;
                }

                // Convertir la cédula en un arreglo de dígitos
                const digits = cedula.split('').map(Number);

                // Algoritmo de validación de cédula
                let sum = 0;
                for (let i = 0; i < 9; i++) {
                    if (i % 2 === 0) { // Posiición par (0, 2, 4, 6, 8)
                        let doubled = digits[i] * 2;
                        if (doubled > 9)
                            doubled -= 9;
                        sum += doubled;
                    } else { // Posición impar (1, 3, 5, 7)
                        sum += digits[i];
                    }
                }
                // El dígito verificador debe ser 10 - (sum % 10), si es 10 debe ser 0
                const digitVerifier = (10 - (sum % 10)) % 10;

                return digitVerifier === digits[9];
            }

            document.addEventListener('DOMContentLoaded', function () {
                const form = document.querySelector('form');
                form.addEventListener('submit', function (event) {
                    const cedulaInput = document.getElementById('registerCedula');
                    const cedula = cedulaInput.value;

                    if (!validarCedula(cedula)) {
                        event.preventDefault(); // Evitar el envío del formulario
                        alert('La cédula ingresada no es válida.');
                        cedulaInput.focus(); // Enfocar el campo de cédula
                    }
                });
            });
        </script>
    </body>
</html>
