package questao4;

public class SefazValidator extends BaseValidator {
    @Override
    public String getName() { return "Validador de Serviço (SEFAZ)"; }
    @Override
    protected long getTimeoutMillis() { return 5000; } // 5 segundos

    @Override
    protected void executeValidation(ValidationContext context) throws ValidationException {
        System.out.println("VALIDA [5]: Consultando SEFAZ online...");
    
    
        if (context.getDocumento().getNumeroNota().equals("999")) {
            throw new ValidationException("SEFAZ rejeitou a nota (simulação).");
        }
        
        System.out.println("VALIDA [5]: SEFAZ OK.");
    }
}