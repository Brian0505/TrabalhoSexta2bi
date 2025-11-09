package questao1;

public class RiskCalculator {

    // Referência à interface Strategy
    private RiskAlgorithm strategy;

    /**
     * O cliente pode injetar a estratégia inicial pelo construtor.
     */
    public RiskCalculator(RiskAlgorithm initialStrategy) {
        this.strategy = initialStrategy;
    }

    /**
     * Decisão de Design: Permite ao cliente trocar a estratégia (algoritmo) 
     * em tempo de execução. Esta é a chave do padrão Strategy e atende
     * ao requisito de troca dinâmica.
     * @param strategy A nova estratégia de cálculo a ser usada.
     */
    public void setStrategy(RiskAlgorithm strategy) {
        System.out.println("\n[SISTEMA] Trocando algoritmo de risco para: " + strategy.getNome());
        this.strategy = strategy;
    }

    public void performCalculation(FinancialContext context) {
        if (strategy == null) {
            System.out.println("[ERRO] Nenhum algoritmo de risco selecionado.");
            return;
        }
        
        
        this.strategy.calculate(context);
    }
}