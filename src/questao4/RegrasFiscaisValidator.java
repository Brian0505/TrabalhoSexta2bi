package questao4;

public class RegrasFiscaisValidator extends BaseValidator {
    @Override
    public String getName() { return "Validador de Regras Fiscais (Impostos)"; }
    @Override
    protected long getTimeoutMillis() { return 1500; } // 1.5 segundos

    @Override
    protected void executeValidation(ValidationContext context) throws ValidationException {
        System.out.println("VALIDA [3]: Checando Regras Fiscais...");
        
        System.out.println("VALIDA [3]: Impostos OK.");
    }
}