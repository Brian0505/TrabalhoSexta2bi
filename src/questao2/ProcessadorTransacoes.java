package questao2;

public interface ProcessadorTransacoes {
    
    /**
     * Autoriza uma transação usando dados modernos.
     * @return Uma RespostaAutorizacao padronizada.
     */
    RespostaAutorizacao autorizar(String cartao, double valor, String moeda);
}