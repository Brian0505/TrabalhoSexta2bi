package questao4;

public class DuplicidadeDBValidator extends BaseValidator {
    private boolean inseriuNoDB = false;
    
    @Override
    public String getName() { return "Validador de Duplicidade (Banco de Dados)"; }
    @Override
    protected long getTimeoutMillis() { return 3000; } // 3 segundos

    @Override
    protected void executeValidation(ValidationContext context) throws ValidationException {
        System.out.println("VALIDA [4]: Checando duplicidade no Banco de Dados...");
       
        System.out.println("VALIDA [4]: OK. Inserindo chave " + context.getDocumento().getNumeroNota() + " no DB para reserva.");
        
        this.inseriuNoDB = true;
    }
    
   
    @Override
    public void rollback(ValidationContext context) {
        if (this.inseriuNoDB) {
            System.out.println("ROLLBACK [4]: Removendo chave " + context.getDocumento().getNumeroNota() + " do DB.");
            this.inseriuNoDB = false;
        }
    }
}