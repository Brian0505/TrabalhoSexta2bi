package questao1;

public class ExpectedShortfallAlgorithm implements RiskAlgorithm {

    @Override
    public void calculate(FinancialContext context) {
        System.out.println("[ALGORITMO] Calculando 'Expected Shortfall' (ES) com volatilidade de " + context.getVolatility());
        
    }
    
    @Override
    public String getNome() {
        return "Expected Shortfall (ES)";
    }
}