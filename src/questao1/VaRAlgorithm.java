package questao1;

public class VaRAlgorithm implements RiskAlgorithm {

    @Override
    public void calculate(FinancialContext context) {
        
        System.out.println("[ALGORITMO] Calculando 'Value at Risk' (VaR) para o portfólio de R$ " + context.getPortfolioValue());
        
    }
    
    @Override
    public String getNome() {
        return "Value at Risk (VaR)";
    }
}