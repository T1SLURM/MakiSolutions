document.addEventListener('DOMContentLoaded', () => {
    // Formulario de registro
    const registerForm = document.getElementById('registerForm');
    const registerEmail = document.getElementById('registerEmail');
    const registerPassword = document.getElementById('registerPassword');
    const registerConfirmPassword = document.getElementById('registerConfirmPassword');

    registerForm.addEventListener('submit', (e) => {
        e.preventDefault(); // Evita el envío del formulario para la validación

        if (!registerEmail.value || !registerPassword.value || !registerConfirmPassword.value) {
            alert('Todos los campos son obligatorios');
            return;
        }

        if (registerPassword.value !== registerConfirmPassword.value) {
            alert('Las contraseñas no coinciden');
            return;
        }

        alert('Registro exitoso. Bienvenido!');
        registerForm.reset(); // Reinicia el formulario después del registro
        $('#registerModal').modal('hide'); // Cierra el modal de registro
    });

    // Formulario de inicio de sesión
    const loginForm = document.getElementById('loginForm');
    const loginEmail = document.getElementById('loginEmail');
    const loginPassword = document.getElementById('loginPassword');

    loginForm.addEventListener('submit', (e) => {
        e.preventDefault(); // Evita el envío del formulario para la validación

        if (!loginEmail.value || !loginPassword.value) {
            alert('Todos los campos son obligatorios');
            return;
        }

        alert('Inicio de sesión exitoso. Bienvenido!');
        loginForm.reset(); // Reinicia el formulario después del inicio de sesión
        $('#loginModal').modal('hide'); // Cierra el modal de inicio de sesión
    });

    // Borrar valores del formulario de inicio de sesión al cerrar el modal
    $('#loginModal').on('hidden.bs.modal', () => {
        loginForm.reset();
    });

    // Modales
    const openPasswordRecoveryModalBtn = document.getElementById("openPasswordRecoveryModal");

    // Abrir el modal de recuperar contraseña
    openPasswordRecoveryModalBtn.addEventListener('click', () => {
        $('#loginModal').modal('hide');
        $('#passwordRecoveryModal').modal('show');
    });

    // Función para ocultar alertas después de 5 segundos
    function hideAlerts() {
        setTimeout(() => {
            const successAlert = document.querySelector('.alert-success');
            const errorAlert = document.querySelector('.alert-danger');

            if (successAlert) {
                successAlert.classList.add('fade-out');
            }

            if (errorAlert) {
                errorAlert.classList.add('fade-out');
            }

            // Eliminar los elementos después de que el desvanecimiento haya terminado
            setTimeout(() => {
                if (successAlert) {
                    successAlert.remove();
                }

                if (errorAlert) {
                    errorAlert.remove();
                }
            }, 2000); // 2 segundos, igual que la duración de la animación de desvanecimiento
        }, 5000); // 5 segundos antes de comenzar el desvanecimiento
    }

    // Llamar a la función para ocultar alertas
    hideAlerts();
});
