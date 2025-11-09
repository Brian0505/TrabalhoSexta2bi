package questao1;

public class StressTestingAlgorithm implements RiskAlgorithm {

    @Override
    public void calculate(FinancialContext context) {
        System.out.println("[ALGORITMO] Executando 'Stress Testing' baseado no índice " + context.getMarketIndex());
        
    }
    
    @Override
    public String getNome() {
        return "Stress Testing";
    }
}