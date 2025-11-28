# IF-Commerce

Olá, hoje faremos um programa usando o design pattern State, ele será 
uma parte da lógica de um e-commerce. Iremos verificar como está o status
de pagamento de um pedido para verificar a possibilidade de enviar ele 
ou não para o destinatário.

## REQUISITOS DE CLASSE

* Teremos uma classe principal chamada Pedido que possuirá os seguintes atributos:
  * ID, do tipo inteiro;
  * Remetente, do tipo texto;
  * Destinatário, do tipo texto;
  * StatusPagamento, seu tipo deve ser definido por você.


* A classe terá um contrutor com os seguintes parâmetros:
  * ID, do tipo inteiro;
  * Remetente, do tipo texto;
  * Destinatário, do tipo texto.


* A classe terá as seguintes funções, além dos getters e setters:
  * aprovarPagamento, do tipo void, sem parâmetros;
  * reprovarPagamento, do tipo void, sem parâmetros;
  * deixarPendentePagamento, do tipo void, sem parâmetros;
  * enviarPedido, do tipo void, sem parâmetros;

## REGRAS DE NEGÓCIO

* O nosso atributo statusPagamento guardará o estado atual do pagamento
do pedido, sendo as possibilidades: APROVADO, REPROVADO e PENDENTE;


* Se o status do pagamento estiver aprovado, deve-se:
  * **Não ser** possível aprovar o pagamento novamente;
  * **Não ser** possível repovar o pagamento;
  * Ser possível alterar o status para PENDENTE;
  * Ser possível enviar o pedido.


* Se o status do pagamento estiver reprovado, deve-se:
    * **Não ser** possível aprovar o pagamento;
    * **Não ser** possível repovar o pagamento novamente;
    * **Não ser** possível deixar o pagamento pendente;
    * **Não ser** possível enviar o pedido.


* Se o status do pagamento estiver pendente, deve-se:
    * Ser possível aprovar o pagamento;
    * Ser possível repovar o pagamento;
    * Ser possível alterar o status para PENDENTE;
    * **Não ser** possível enviar o pedido.

* Todo objeto Pedido criado deve iniciar seu statusPagamento como PENDENTE;


* Cada uma das funções da classe Pedido deve mostrar no console uma mensagem 
de sucesso ou fracasso, se foi ou não alterado algo, e no caso de não ter sido
alterado, deve mostrar o motivo. Exemplo: Na saída da função aprovar o pagamento
quando o status for reprovado, pode mostrar a mensagem 'Não é possível aprovar o
pagamento, pois ele já foi reprovado'. A mensagem informa que foi um fracasso a 
solicitação dele, que não foi alterado e o motivo.