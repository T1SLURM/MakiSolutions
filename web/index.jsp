<%-- 
    Document   : index
    Created on : 11/07/2024, 20:28:58
    Author     : User
--%>

<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="ModeloDAO.PerfilDAO"%>
<%@page import="Modelo.Perfil"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>MAKI Solutions</title>
        <meta http-equiv="Cache-Control" content="no-cache, no-store, must-revalidate">
        <meta http-equiv="Pragma" content="no-cache">
        <meta http-equiv="Expires" content="0">
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
        <link href="index.css" rel="stylesheet">
        <link rel="icon" type="image/png" href="img/3cf01029-2f31-4ffe-93e0-3d750644ecb9.png">
    </head>
    <body>

        <nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm">
            <a class="navbar-brand" href="#">
                <img src="img/maki.png" alt="Logo">
            </a>
            <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ml-auto">
                    <li class="nav-item">
                        <button id="loginNavButton" type="button" class="btn btn-primary" data-toggle="modal" data-target="#loginModal">Inicio de Sesión</button>
                    </li>
                </ul>
            </div>
        </nav>
        <%
            if (request.getAttribute("mensajeExito") != null || (request.getAttribute("mensajeError") != null)) {
        %>
        <div class="container mt-4" name="div_alerta">
            <div class="row">
                <div class="col-md-8 offset-md-2">
                    <!-- Alerta de éxito -->
                    <div class="alert alert-success alert-floating <% if (request.getAttribute("mensajeExito") == null) { %> d-none <% }%>" role="alert">
                        <button type="button" class="close" aria-label="Close" onclick="this.parentElement.remove()">
                            <span aria-hidden="true">&times;</span>
                        </button>
                        <%= request.getAttribute("mensajeExito")%>
                    </div>
                    <!-- Alerta de error -->
                    <div class="alert alert-danger alert-floating <% if (request.getAttribute("mensajeError") == null) { %> d-none <% }%>" role="alert">
                        <button type="button" class="close" aria-label="Close" onclick="this.parentElement.remove()">
                            <span aria-hidden="true">&times;</span>
                        </button>
                        <%= request.getAttribute("mensajeError")%>
                    </div>
                </div>
            </div>
        </div>
        <%
                request.setAttribute("mensajeExito", null);
                request.setAttribute("mensajeError", null);
            }
        %>

        <div class="container-fluid mt-3">
            <div class="jumbotron text-center bg-primary text-white shadow">
                <h1 class="display-4">Bienvenidos a Nuestra Empresa de Incidencias Informáticas</h1>
                <p class="lead">Soluciones rápidas y efectivas a todos sus problemas informáticos.</p>
                <hr class="my-4 bg-light">
                <p>Nuestro equipo de expertos está disponible las 24 horas del día, los 7 días de la semana, para asegurarse de que sus sistemas funcionen de manera óptima.</p>
                <button class="btn btn-light btn-lg" data-toggle="modal" data-target="#registerModal">Regístrese Ahora</button>
            </div>

            <div class="row">
                <div class="col-lg-4 col-md-6 mb-4">
                    <div class="card shadow">
                        <div class="card-body">
                            <h3 class="text-center">Soporte Técnico</h3>
                            <p class="text-center">Ofrecemos soporte técnico remoto para resolver cualquier problema que pueda surgir con su hardware o software.</p>
                        </div>
                    </div>
                </div>
                <div class="col-lg-4 col-md-6 mb-4">
                    <div class="card shadow">
                        <div class="card-body">
                            <h3 class="text-center">Mantenimiento de Hardware y Software</h3>
                            <p class="text-center">Mantenemos sus equipos y software en óptimas condiciones de manera remota, previniendo problemas antes de que ocurran.</p>
                        </div>
                    </div>
                </div>
                <div class="col-lg-4 mb-4">
                    <div class="card shadow">
                        <div class="card-body">
                            <h3 class="text-center">Gestión de Redes</h3>
                            <p class="text-center">Administramos y optimizamos su infraestructura de red para garantizar un rendimiento y seguridad excepcionales.</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Modal de Inicio de Sesión -->
        <div class="modal fade" id="loginModal" tabindex="-1" aria-labelledby="loginModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title" id="loginModalLabel">Inicio de Sesión</h5>
                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="loginForm" action="Controlador" autocomplete="off">
                            <div class="form-group">
                                <label for="loginEmail">Correo Electrónico</label>
                                <input type="email" class="form-control" id="loginEmail" placeholder="Ingrese su correo" name="txtCorreo" required>
                            </div>
                            <div class="form-group">
                                <label for="loginPassword">Contraseña</label>
                                <input type="password" class="form-control" id="loginPassword" placeholder="Ingrese su contraseña" name="txtPassword" required>
                            </div>
                            <input name="accion" value="iniciarSesion" hidden>
                            <button type="submit" class="btn btn-primary btn-block">Iniciar Sesión</button>
                        </form>
                        <button id="openPasswordRecoveryModal" class="btn btn-link mt-3" data-toggle="modal" data-target="#passwordRecoveryModal">¿Olvidaste tu contraseña?</button>
                    </div>

                </div>
            </div>
        </div>

        <!-- Modal de Registro -->
        <div class="modal fade" id="registerModal" tabindex="-1" aria-labelledby="registerModalLabel" aria-hidden="true">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title" id="registerModalLabel">Registro</h5>
                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="registerForm" action="Controlador" autocomplete="off">
                            <div class="form-group">
                                <label for="registerName">Nombre</label>
                                <input type="text" class="form-control" id="registerName" placeholder="Ingrese su nombre" name="txtNombre" required>
                            </div>
                            <div class="form-group">
                                <label for="registerCedula">Cédula</label>
                                <input type="text" class="form-control" id="registerCedula" placeholder="Ingrese su cédula de identidad" name="txtCedula" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <div class="form-group">
                                <label for="registerEmail">Correo Electrónico</label>
                                <input type="email" class="form-control" id="registerEmail" placeholder="Ingrese su correo" name="txtCorreo" required>
                            </div>
                            <div class="form-group">
                                <label for="registerPhone">Teléfono</label>
                                <input type="text" class="form-control" id="registerPhone" placeholder="Ingrese su teléfono" name="txtTelefono" required pattern="\d{10}" title="El telefono debe tener exactamente 10 dígitos." required>
                                <small class="form-text text-muted">Solo se permiten números. Puede iniciar con 0.</small>
                            </div>
                            <div class="form-group">
                                <label for="registerAddress">Dirección de Domicilio</label>
                                <input type="text" class="form-control" id="registerAddress" placeholder="Ingrese su dirección" name="txtDireccion" required>
                            </div>
                            <div class="form-group">
                                <input name="txtPerfil" value="2" id="registerPerfil" hidden>
                            </div>
                            <div class="form-group">
                                <label for="registerPassword">Contraseña</label>
                                <input type="password" class="form-control" id="registerPassword" placeholder="Ingrese su contraseña" name="txtPassword" 
                                       pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}" 
                                       title="La contraseña debe tener al menos 8 caracteres e incluir al menos un número, una letra mayúscula, una letra minúscula y un carácter especial." 
                                       required>
                            </div>
                            <div class="form-group">
                                <label for="registerConfirmPassword">Confirmar Contraseña</label>
                                <input type="password" class="form-control" id="registerConfirmPassword" placeholder="Confirme su contraseña" required>
                            </div>
                            <input name="accion" value="RegistrarUsuario" hidden>
                            <button type="submit" class="btn btn-secondary btn-block">Registrar</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>


        <!-- Modal de Recuperacion de Contraseña -->
        <div class="modal fade" id="passwordRecoveryModal" tabindex="-1" aria-labelledby="registerModalLabel" aria-hidden="true">
            <div class="modal-dialog"  style="max-width: 525px;">
                <div class="modal-content">
                    <div class="modal-header bg-primary text-white">
                        <h5 class="modal-title" id="registerModalLabel">Cambiar Contraseña</h5>
                        <button type="button" class="close text-white" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <form id="recuperacionForm" action="Controlador" autocomplete="off">
                            <div class="form-group">
                                <label for="registerEmail">Correo Electrónico</label>
                                <input type="email" class="form-control" id="registerEmail" placeholder="Ingrese su correo" name="txtCorreo" required>
                            </div>
                            <div class="form-group">
                                <label for="registerCedula">Cédula</label>
                                <input type="text" class="form-control" id="cambioCedula" placeholder="Ingrese su cédula de identidad" name="txtCedula" pattern="\d{10}" title="La cédula debe tener exactamente 10 dígitos." required>
                            </div>
                            <div class="form-group">
                                <label for="registerPassword">Contraseña</label>
                                <input type="password" class="form-control" id="registerPassword" placeholder="Ingrese su contraseña" name="txtPassword" pattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}" 
                                       title="La contraseña debe tener al menos 8 caracteres e incluir al menos un número, una letra mayúscula, una letra minúscula y un carácter especial."  required>
                            </div>
                            <div class="form-group">
                                <label for="registerConfirmPassword">Confirmar Contraseña</label>
                                <input type="password" class="form-control" id="registerConfirmPassword" placeholder="Confirme su contraseña" required>
                            </div>
                            <input name="accion" value="cambiarContrasenia" hidden>
                            <button type="submit" class="btn btn-secondary btn-block">Cambiar Contraseña</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        <footer class="bg-light text-center text-lg-start mt-5">
            <div class="container p-4">
                <div class="row">
                    <div class="col-lg-12">
                        <h5 class="text-uppercase">Contacto</h5>
                        <p>Teléfono: <a href="tel:+593978722376">0978722376</a></p>
                        <p>Email: <a href="mailto:maxisrael98manzana@gmail.com">maki@solutions.com</a></p>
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
        <script src="index.jsx"></script>
        <script>
                            document.addEventListener('DOMContentLoaded', () => {
                                // Función para ocultar el contenedor de alertas después de 5 segundos
                                function hideAlertContainer() {
                                    setTimeout(() => {
                                        const alertContainer = document.querySelector('[name="div_alerta"]');
                                        if (alertContainer) {
                                            alertContainer.classList.add('hidden');
                                            // Eliminar el contenedor después de que el desvanecimiento haya terminado
                                            setTimeout(() => {
                                                alertContainer.remove();
                                            }, 2000); // 2 segundos, igual que la duración de la animación de desvanecimiento
                                        }
                                    }, 3000); // 3 segundos antes de comenzar el desvanecimiento
                                }

                                // Función para controlar el estado del botón de inicio de sesión
                                function controlLoginButton() {
                                    const loginButton = document.getElementById('loginNavButton');
                                    const disabledUntil = sessionStorage.getItem('loginDisabledUntil');
                                    const currentTime = Date.now();

                                    if (disabledUntil && currentTime < disabledUntil) {
                                        loginButton.disabled = true;
                                        setTimeout(() => {
                                            loginButton.disabled = false;
                                            sessionStorage.removeItem('loginDisabledUntil');
                                        }, disabledUntil - currentTime);
                                    }

                                    // Escucha el evento de envío del formulario de inicio de sesión
                                    document.getElementById('loginForm').addEventListener('submit', (event) => {
                                        if (loginButton.disabled) {
                                            event.preventDefault(); // Evita el envío del formulario si el botón está deshabilitado
                                        } else {
                                            // Aquí podrías añadir lógica para contar intentos fallidos
                                            // Ejemplo: aumentar el contador de intentos fallidos en el servidor
                                        }
                                    });
                                }

                                // Función para validar la cédula ecuatoriana
                                function validarCedula(cedula) {
                                    // Validar que la cédula tenga 10 dígitos
                                    if (cedula.length !== 10) {
                                        return false;
                                    }

                                    // Convertir la cédula en un arreglo de dígitos
                                    const digits = cedula.split('').map(Number);

                                    // El primer dígito debe ser entre 1 y 2
                                    if (digits[0] < 1 || digits[0] > 2) {
                                        return false;
                                    }

                                    // Algoritmo de validación de cédula
                                    let sum = 0;
                                    for (let i = 0; i < 9; i++) {
                                        let value = digits[i];
                                        if (i % 2 === 0) { // Posición par (0, 2, 4, 6, 8)
                                            value *= 2;
                                            if (value > 9) {
                                                value -= 9;
                                            }
                                        }
                                        sum += value;
                                    }

                                    // El dígito verificador debe ser 10 - (sum % 10), si es 10 debe ser 0
                                    const digitVerifier = (10 - (sum % 10)) % 10;

                                    return digitVerifier === digits[9];
                                }

                                // Función para validar el formulario de recuperación de contraseña
                                function validarFormularioRecuperacion() {
                                    const passwordRecoveryForm = document.getElementById('recuperacionForm');
                                    if (passwordRecoveryForm) {
                                        passwordRecoveryForm.addEventListener('submit', function (event) {
                                            const cedulaInput = document.getElementById('cambioCedula');
                                            const cedula = cedulaInput ? cedulaInput.value : '';

                                            if (!validarCedula(cedula)) {
                                                event.preventDefault(); // Evitar el envío del formulario
                                                alert('La cédula ingresada no es válida.');
                                                if (cedulaInput) {
                                                    cedulaInput.focus(); // Enfocar el campo de cédula
                                                }
                                            }
                                        });
                                    }
                                }

                                // Función para validar el formulario de registro
                                function validarFormularioRegistro() {
                                    const registerForm = document.getElementById('registerForm');
                                    if (registerForm) {
                                        registerForm.addEventListener('submit', function (event) {
                                            const cedulaInput = document.getElementById('registerCedula');
                                            const cedula = cedulaInput ? cedulaInput.value : '';

                                            if (!validarCedula(cedula)) {
                                                event.preventDefault(); // Evitar el envío del formulario
                                                alert('La cédula ingresada no es válida.');
                                                cedulaInput.focus(); // Enfocar el campo de cédula
                                            }
                                        });
                                    }
                                }

                                // Llamar a las funciones
                                hideAlertContainer();
                                controlLoginButton();
                                validarFormularioRecuperacion();
                                validarFormularioRegistro();
                            });

        </script>

    </body>
</html>
