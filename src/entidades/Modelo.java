public String procesarSolicitud(String mensaje) {
    try {
        String[] partes = mensaje.split("\\|");
        String comando = partes[0];

        switch (comando) {

            case "REGISTRAR":
                Usuario u = new Usuario(
                        partes[1],
                        partes[2],
                        partes[3],
                        partes[4],
                        Boolean.parseBoolean(partes[5])
                );
                usuarios.add(u);
                return "Usuario registrado";

            case "ASIGNAR":
                Usuario usuario = buscarUsuario(partes[1]);
                if (usuario == null) return "Usuario no encontrado";
                tarjeta.asignarTarjeta(usuario);
                return "Tarjeta asignada";

            case "RECARGAR":
                return tarjeta.cargarSaldo(
                        partes[1],
                        Double.parseDouble(partes[2])
                );

            case "PAGAR":
                return tarjeta.pagarPasaje(partes[1]);

            case "CONSULTAR":
                Usuario us = buscarUsuario(partes[1]);
                if (us == null) return "No existe";
                return us.toString();

            default:
                return "Comando no válido";
        }

    } catch (Exception e) {
        return "Error procesando solicitud: " + e.getMessage();
    }
}