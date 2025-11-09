package questao1;

public class FinancialContext {
    private double portfolioValue;
    private double volatility;
    private String marketIndex;
    // Outros N parâmetros poderiam ser adicionados aqui

    public FinancialContext(double portfolioValue, double volatility, String marketIndex) {
        this.portfolioValue = portfolioValue;
        this.volatility = volatility;
        this.marketIndex = marketIndex;
    }

    // Getters para os algoritmos usarem
    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getVolatility() {
        return volatility;
    }

    public String getMarketIndex() {
        return marketIndex;
    }
}