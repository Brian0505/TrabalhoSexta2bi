package questao3;

public class Main {
    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear(); // Inicia DESLIGADA

        // Simulação 1: Caminho feliz para Emergência
        System.out.println("\n--- SIMULAÇÃO 1: CAMINHO PARA EMERGÊNCIA ---");
        usina.iniciar(); // DESLIGADA -> OPERACAO_NORMAL
        usina.setTemperatura(250);
        usina.setTemperatura(310); // OPERACAO_NORMAL -> ALERTA_AMARELO
        usina.setTemperatura(410); // ALERTA_AMARELO -> ALERTA_VERMELHO
        usina.falharSistemaResfriamento(); // ALERTA_VERMELHO -> EMERGENCIA
        usina.desligar(); // EMERGENCIA -> DESLIGADA
        
        // Simulação 2: Recuperação de Alerta
        System.out.println("\n--- SIMULAÇÃO 2: RECUPERAÇÃO DE ALERTA ---");
        usina.iniciar(); // DESLIGADA -> OPERACAO_NORMAL
        usina.setTemperatura(350); // OPERACAO_NORMAL -> ALERTA_AMARELO
        usina.setTemperatura(290); // ALERTA_AMARELO -> OPERACAO_NORMAL
        
        // Simulação 3: Modo Manutenção (Override)
        System.out.println("\n--- SIMULAÇÃO 3: MODO MANUTENÇÃO ---");
        usina.setTemperatura(320); // OPERACAO_NORMAL -> ALERTA_AMARELO
        usina.entrarManutencao(); // ALERTA_AMARELO -> MANUTENCAO
        // Ações são ignoradas em manutenção:
        usina.setTemperatura(500); // Não deve transitar para ALERTA_VERMELHO
        usina.falharSistemaResfriamento(); // Não deve transitar para EMERGENCIA
        usina.sairManutencao(); // MANUTENCAO -> ALERTA_AMARELO (estado salvo)
        
        // A usina agora reage novamente:
        usina.setTemperatura(200); // ALERTA_AMARELO -> OPERACAO_NORMAL
        
        System.out.println("\nSimulação concluída. Estado final: " + usina.getStatus());
    }
}
