function mostrarMensaje() {
    alert("La incidencia será visible a los técnicos");
}

// Obtener la fecha de hoy en formato YYYY-MM-DD
let today = new Date().toISOString().split('T')[0];
document.getElementById('fechaNueva').setAttribute('min', today);

