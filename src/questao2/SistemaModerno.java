package questao2;

public class SistemaModerno {

    public static void main(String[] args) {
        
        SistemaBancarioLegado sistemaLegado = new SistemaBancarioLegado();

        
        ProcessadorTransacoes processador = new LegadoBancarioAdapter(sistemaLegado);

        
        System.out.println("[CLIENTE] Enviando transação de R$ 150.75...");
        RespostaAutorizacao resp1 = processador.autorizar("1234-5678-9012-3456", 150.75, "BRL");
        
       
        System.out.println("[CLIENTE] Resposta recebida: " + resp1);
        
        System.out.println("\n--- Outra Transação ---");
        
        System.out.println("[CLIENTE] Enviando transação de R$ 5000.00...");
        RespostaAutorizacao resp2 = processador.autorizar("9876-5432-1098-7654", 5000.00, "USD");
        System.out.println("[CLIENTE] Resposta recebida: " + resp2);
    }
}