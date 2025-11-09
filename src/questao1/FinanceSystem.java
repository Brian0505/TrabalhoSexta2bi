package questao1;

public class FinanceSystem {

    public static void main(String[] args) {
        
       
        FinancialContext context = new FinancialContext(1000000.0, 0.15, "S&P 500");

        
        RiskCalculator calculator = new RiskCalculator(new VaRAlgorithm());

        System.out.println("Executando cálculo inicial...");
        calculator.performCalculation(context);

       
        calculator.setStrategy(new StressTestingAlgorithm());
        calculator.performCalculation(context);

       
        calculator.setStrategy(new ExpectedShortfallAlgorithm());
        calculator.performCalculation(context);
    }
}
