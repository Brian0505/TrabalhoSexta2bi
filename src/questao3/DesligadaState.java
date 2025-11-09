package questao3;

public class DesligadaState extends BaseState {
    
    @Override
    public String getStatus() {
        return "DESLIGADA";
    }

    @Override
    public void iniciar(UsinaNuclear usina) {
        System.out.println("Iniciando usina...");
        usina.setEstado(new OperacaoNormalState());
    }

    @Override
    public void entrarManutencao(UsinaNuclear usina) {
        System.out.println("Entrando em manutenção a partir do estado DESLIGADA.");
       
        usina.setEstado(new ManutencaoState(this));
    }
}