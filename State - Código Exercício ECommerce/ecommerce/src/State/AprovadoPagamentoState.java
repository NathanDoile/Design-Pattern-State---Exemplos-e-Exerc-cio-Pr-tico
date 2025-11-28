package State;

import Domain.Pedido;

public class AprovadoPagamentoState implements StatusPagamentoState{

    private Pedido pedido;

    public AprovadoPagamentoState(Pedido pedido){
        this.pedido = pedido;
    }

    @Override
    public void aprovarPagamento() {

        System.out.println("Pagamento já aprovado!");
    }

    @Override
    public void reprovarPagamento() {

        System.out.println("Pagamento aprovado, não é possível reprovar ele.");
    }

    @Override
    public void deixarPendentePagamento() {

        pedido.setStatusPagamentoState(new PendentePagamentoState(pedido));

        System.out.println("Status do pagamento alterado para PENDENTE.");
    }

    @Override
    public void enviarPedido() {

        System.out.println("Pedido enviado!");
    }
}
