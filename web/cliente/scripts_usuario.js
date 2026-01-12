// Obtener referencias a los elementos relevantes del formulario
const equipoSelect = document.getElementById('equipo');
const tipoSelect = document.getElementById('tipo');
const otroEquipoContainer = document.getElementById('otroEquipoContainer');
const otroTipoContainer = document.getElementById('otroTipoContainer');

// Agregar event listener para cambios en el selector de Equipo
equipoSelect.addEventListener('change', function () {
    if (equipoSelect.value === 'equipo4') {
        otroEquipoContainer.style.display = 'block';
    } else {
        otroEquipoContainer.style.display = 'none';
        document.getElementById('otroEquipo').value = ''; // Limpiar el campo si se oculta
    }
});

// Agregar event listener para cambios en el selector de Tipo de Incidencia
tipoSelect.addEventListener('change', function () {
    if (tipoSelect.value === 'tipo4') {
        otroTipoContainer.style.display = 'block';
    } else {
        otroTipoContainer.style.display = 'none';
        document.getElementById('otroTipo').value = ''; // Limpiar el campo si se oculta
    }
});

function setStarRating(value) {
    const starRatingElement = document.querySelector('.stars-inner');
    const percentage = (value / 5) * 100;
    starRatingElement.style.width = `${percentage}%`;
}

// Ejemplo de uso
setStarRating(3.5); // Muestra 3.5 estrellas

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
function validarFormularioEditarUsuario() {
    const passwordRecoveryForm = document.getElementById('editarPerfilForm');
    if (passwordRecoveryForm) {
        passwordRecoveryForm.addEventListener('submit', function (event) {
            const cedulaInput = document.getElementById('dniPerfil');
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
validarFormularioEditarUsuario();
