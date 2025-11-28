import Domain.Pedido;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pedido pedidoI = new Pedido(1, "Amazon",
                "Roberto");

        System.out.println("Pedido do Roberto\n");

        pedidoI.deixarPendentePagamento();
        pedidoI.enviarPedido();
        pedidoI.aprovarPagamento();
        pedidoI.reprovarPagamento();
        pedidoI.enviarPedido();

        System.out.println("\n\n");

        Pedido pedidoII = new Pedido(2, "Apple",
                "Sérgio");

        System.out.println("Pedido do Sérgio\n");

        pedidoII.reprovarPagamento();
        pedidoII.enviarPedido();
        pedidoII.aprovarPagamento();
        pedidoII.deixarPendentePagamento();
    }
}