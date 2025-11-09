package questao1;

public interface RiskAlgorithm {
    
    /**
     * Executa o cálculo de risco com base no contexto financeiro.
     * @param context O objeto contendo todos os dados necessários.
     */
    void calculate(FinancialContext context);
    
    String getNome(); 
}