package questao3;

public class ManutencaoState extends BaseState {
    
    private UsinaState estadoAnterior;

    /**
     * Decisão de Design: O estado de manutenção armazena o estado
     * anterior para poder restaurá-lo, cumprindo o requisito de "override".
     */
    public ManutencaoState(UsinaState estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
        System.out.println("A usina está em manutenção. O estado anterior era: " + estadoAnterior.getStatus());
    }

    @Override
    public String getStatus() {
        return "MANUTENCAO";
    }

    @Override
    public void sairManutencao(UsinaNuclear usina) {
        System.out.println("Saindo do modo de manutenção...");
        // Restaura o estado que a usina estava antes da manutenção
        usina.setEstado(this.estadoAnterior);
    }
    
    // Em manutenção, a usina não reage a verificações
    @Override
    public void verificarCondicoes(UsinaNuclear usina) {
        System.out.println("Usina em manutenção. Verificação de condições ignorada.");
    }
}
