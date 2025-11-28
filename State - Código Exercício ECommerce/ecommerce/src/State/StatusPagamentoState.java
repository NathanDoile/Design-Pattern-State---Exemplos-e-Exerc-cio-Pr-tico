package State;

public interface StatusPagamentoState {

    void aprovarPagamento();

    void reprovarPagamento();

    void deixarPendentePagamento();

    void enviarPedido();
}
