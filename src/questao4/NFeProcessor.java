package questao4;

public class NFeProcessor {

    private Validator chain;

    public NFeProcessor() {
        
        Validator v1 = new SchemaXMLValidator();
        Validator v2 = new CertificadoDigitalValidator();
        Validator v3 = new RegrasFiscaisValidator();
        Validator v4 = new DuplicidadeDBValidator();
        Validator v5 = new SefazValidator();

        v1.setNext(v2);
        v2.setNext(v3);
        v3.setNext(v4);
        v4.setNext(v5);
        
        this.chain = v1;
    }

   
    public boolean processar(DocumentoFiscal doc) {
        ValidationContext context = new ValidationContext(doc);
        System.out.println("\n--- PROCESSANDO NOTA: " + doc.getNumeroNota() + " ---");
        
        try {
            
            this.chain.validate(context);
            System.out.println("VALIDAÇÃO CONCLUÍDA COM SUCESSO!");
            return true;
            
        } catch (ValidationException e) {
           
            System.out.println("VALIDAÇÃO INTERROMPIDA.");
           
            context.rollbackAll();
            return false;
            
        } finally {
            System.out.println("--- FIM DO PROCESSAMENTO (Falhas: " + context.getFailureCount() + ") ---");
        }
    }

    public static void main(String[] args) {
        NFeProcessor processor = new NFeProcessor();

       
        DocumentoFiscal docSucesso = new DocumentoFiscal("<xml>...</xml>", "123");
        processor.processar(docSucesso);

        
        DocumentoFiscal docFalhaSefaz = new DocumentoFiscal("<xml>...</xml>", "999");
        processor.processar(docFalhaSefaz);

      
        DocumentoFiscal docFalhaXML = new DocumentoFiscal("", "456");
        processor.processar(docFalhaXML);
    }
}