package solid.d.mas_ejemplos.notificaciones_pedidos.mal;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("P-001", "cliente@correo.com");
        pedido.confirmar();
        // ¿Quieres notificar por SMS? Hay que modificar Pedido.
        // ¿Quieres testear sin servidor SMTP? Imposible.
    }
}