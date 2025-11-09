package questao4;

public class CertificadoDigitalValidator extends BaseValidator {
    @Override
    public String getName() { return "Validador de Certificado Digital"; }
    @Override
    protected long getTimeoutMillis() { return 2000; } // 2 segundos

    @Override
    protected void executeValidation(ValidationContext context) throws ValidationException {
        System.out.println("VALIDA [2]: Checando Certificado Digital...");
        // Lógica dummy...
        System.out.println("VALIDA [2]: Certificado OK.");
    }
}