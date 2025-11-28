package Domain;

import State.PendentePagamentoState;
import State.StatusPagamentoState;

public class Pedido {

    private int id;

    private String remetente;

    private String destinatario;

    private StatusPagamentoState statusPagamentoState;

    public Pedido(int id, String remetente, String destinatario){
        this.id = id;
        this.remetente = remetente;
        this.destinatario = destinatario;
        this.statusPagamentoState = new PendentePagamentoState(this);
    }

    public void aprovarPagamento(){
        statusPagamentoState.aprovarPagamento();
    }

    public void reprovarPagamento(){
        statusPagamentoState.reprovarPagamento();
    }

    public void deixarPendentePagamento(){
        statusPagamentoState.deixarPendentePagamento();
    }

    public void enviarPedido(){
        statusPagamentoState.enviarPedido();
    }

    public void setStatusPagamentoState(StatusPagamentoState statusPagamentoState){
        this.statusPagamentoState = statusPagamentoState;
    }
}
