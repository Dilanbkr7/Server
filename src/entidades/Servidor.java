public void iniciar() {
    try (DatagramSocket socket = new DatagramSocket(puerto)) {
        System.out.println("Servidor UDP iniciado en puerto " + puerto);
        System.out.println("Esperando clientes...");

        byte[] bufferEntrada = new byte[1024];

        while (true) {

            DatagramPacket paqueteEntrada = new DatagramPacket(bufferEntrada, bufferEntrada.length);
            socket.receive(paqueteEntrada);

            String mensajeRecibido = new String(
                    paqueteEntrada.getData(),
                    0,
                    paqueteEntrada.getLength()
            ).trim();

            String ipCliente = paqueteEntrada.getAddress().getHostAddress();
            int puertoCliente = paqueteEntrada.getPort();

            String idCliente = ipCliente + ":" + puertoCliente;
            System.out.println("Recibido de [" + idCliente + "]: " + mensajeRecibido);

            // 🔥 AQUÍ estaba tu error
            String respuestaServidor = modelo.procesarSolicitud(mensajeRecibido);

            byte[] bufferSalida = respuestaServidor.getBytes();
            DatagramPacket paqueteSalida = new DatagramPacket(
                    bufferSalida,
                    bufferSalida.length,
                    paqueteEntrada.getAddress(),
                    puertoCliente
            );

            socket.send(paqueteSalida);
        }

    } catch (Exception e) {
        System.err.println("Error en el servidor UDP: " + e.getMessage());
        e.printStackTrace();
    }
}