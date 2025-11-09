package questao3;

public class EmergenciaState extends BaseState {
    
    @Override
    public String getStatus() {
        return "EMERGENCIA";
    }

    @Override
    public void desligar(UsinaNuclear usina) {
        System.out.println("Iniciando desligamento de emergência...");
        usina.setEstado(new DesligadaState());
    }

    // Decisão de Design: Não se pode entrar em manutenção
    // ou fazer outras ações durante uma emergência.
}