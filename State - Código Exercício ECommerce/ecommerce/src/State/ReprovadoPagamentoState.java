package State;

import Domain.Pedido;

public class ReprovadoPagamentoState implements StatusPagamentoState {

    private Pedido pedido;

    public ReprovadoPagamentoState(Pedido pedido) {

        this.pedido = pedido;
    }


    @Override
    public void aprovarPagamento() {

        System.out.println("Pagamento reprovado, não é possível aprová-lo.");
    }

    @Override
    public void reprovarPagamento() {

        System.out.println("Pagamento já reprovado!");
    }

    @Override
    public void deixarPendentePagamento() {

        System.out.println("Pagamento reprovado, não é possível deixar pendente.");
    }

    @Override
    public void enviarPedido() {

        System.out.println("Pagamento reprovado, não é possível enviar o pedido.");
    }
}
