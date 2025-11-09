package questao4;

public class SchemaXMLValidator extends BaseValidator {
    @Override
    public String getName() { return "Validador de Schema XML"; }
    @Override
    protected long getTimeoutMillis() { return 1000; } // 1 segundo

    @Override
    protected void executeValidation(ValidationContext context) throws ValidationException {
        System.out.println("VALIDA [1]: Checando Schema XML...");
        if (context.getDocumento().getXmlContent() == null || context.getDocumento().getXmlContent().isEmpty()) {
            throw new ValidationException("XML está vazio.");
        }
        // Lógica dummy de validação XSD...
        System.out.println("VALIDA [1]: Schema XML OK.");
    }
}