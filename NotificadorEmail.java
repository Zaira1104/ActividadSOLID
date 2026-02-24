public class NotificadorEmail implements INotificador {
    private String servidorSMTP = "smtp.tienda.com";

    @Override
    public void enviarConfirmacion(String mensaje) {
        // Simulación de envío de correo
        System.out.println("Enviando Email vía " + servidorSMTP + ": " + mensaje);
    }
}