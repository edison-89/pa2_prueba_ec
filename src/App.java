import com.edu.uce.negocio.Pedido;
import com.edu.uce.negocio.PedidoService;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Pedido pedido = new Pedido("Edison Cayambe", "Coca Cola", 1200, "edisonc_89@hotmail.com");

        PedidoService service = new PedidoService();
        service.registar(pedido);
    }
}
