package questao3;

public interface UsinaState {

    /**
     * Ocorre quando os sensores detectam uma mudança (ex: temperatura, pressão).
     * Os estados usam isso para verificar se uma transição é necessária.
     * @param usina O objeto de contexto (UsinaNuclear).
     */
    void verificarCondicoes(UsinaNuclear usina);

    
    void iniciar(UsinaNuclear usina);

    
    void desligar(UsinaNuclear usina);

   
    void entrarManutencao(UsinaNuclear usina);

   
    void sairManutencao(UsinaNuclear usina);
    
    
    String getStatus();
}