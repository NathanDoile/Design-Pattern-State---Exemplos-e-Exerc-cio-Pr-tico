package State;

import Domain.Pedido;

public class PendentePagamentoState implements StatusPagamentoState {

    private Pedido pedido;

    public PendentePagamentoState(Pedido pedido){
        this.pedido = pedido;
    }
    
    @Override
    public void aprovarPagamento() {

        pedido.setStatusPagamentoState(new AprovadoPagamentoState(pedido));

        System.out.println("Status do pedido alterado para APROVADO!");
    }

    @Override
    public void reprovarPagamento() {

        pedido.setStatusPagamentoState(new ReprovadoPagamentoState(pedido));

        System.out.println("Status do pedido alterado para REPROVADO!");
    }

    @Override
    public void deixarPendentePagamento() {

        System.out.println("Pagamento já está pendente.");
    }

    @Override
    public void enviarPedido() {

        System.out.println("Não é possível enviar pedido sem o pagamento estar aprovado.");
    }
}
