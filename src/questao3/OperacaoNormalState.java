package questao3;

public class OperacaoNormalState extends BaseState {
    
    @Override
    public String getStatus() {
        return "OPERACAO_NORMAL";
    }

    @Override
    public void desligar(UsinaNuclear usina) {
        System.out.println("Desligando usina...");
        usina.setEstado(new DesligadaState());
    }

    @Override
    public void entrarManutencao(UsinaNuclear usina) {
        System.out.println("Entrando em manutenção a partir de OPERACAO_NORMAL.");
        usina.setEstado(new ManutencaoState(this));
    }

    @Override
    public void verificarCondicoes(UsinaNuclear usina) {
        // Regra: OPERACAO_NORMAL → ALERTA_AMARELO: se temperatura > 300°C
        if (usina.getTemperatura() > 300) {
            System.out.println("PERIGO: Temperatura > 300°C!");
            usina.setEstado(new AlertaAmareloState());
        }
    }
}
