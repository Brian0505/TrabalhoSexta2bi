package questao4;

import java.util.Stack;


public class ValidationContext {
    private DocumentoFiscal documento;
    private int failureCount = 0;
    private static final int MAX_FAILURES = 3;
    
    
    private Stack<Validator> executedValidators = new Stack<>();

    public ValidationContext(DocumentoFiscal documento) {
        this.documento = documento;
    }
    
    public DocumentoFiscal getDocumento() {
        return documento;
    }
    
    public void addFailure(String message) {
        System.out.println("FALHA: " + message);
        this.failureCount++;
    }
    
    public int getFailureCount() {
        return failureCount;
    }
    
    
    public boolean isBreakerTripped() {
        return this.failureCount >= MAX_FAILURES;
    }
    
   
    public void addExecutedValidator(Validator validator) {
        this.executedValidators.push(validator);
    }
    
    
    public void rollbackAll() {
        System.out.println("--- INICIANDO ROLLBACK ---");
        while (!executedValidators.isEmpty()) {
            Validator validator = executedValidators.pop();
            validator.rollback(this);
        }
        System.out.println("--- ROLLBACK CONCLUÍDO ---");
    }
}