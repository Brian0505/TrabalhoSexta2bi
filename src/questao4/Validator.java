package questao4;

public interface Validator {
   
    void setNext(Validator next);
    
    /**
     * Executa a validação.
     * @param context O contexto do documento.
     * @throws ValidationException Se a validação falhar.
     */
    void validate(ValidationContext context) throws ValidationException;
    
    /**
     * Desfaz qualquer alteração que o validador tenha feito.
     * @param context O contexto do documento.
     */
    void rollback(ValidationContext context);
}