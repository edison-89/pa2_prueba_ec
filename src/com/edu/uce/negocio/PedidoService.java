package com.edu.uce.negocio;

public class PedidoService {
    public void registar(Pedido pedido) {
        System.out.println("Registranbdo pedido");
        System.out.println("cliente: " + pedido.getCliente());
        System.out.println("Total:" + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        NotificadorMail n1 = new NotificadorMail();
        n1.enviar(pedido.getCorreo(), "Se ha creado un pedido para ser atendido");
    }
}
