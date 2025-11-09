package questao3;

public abstract class BaseState implements UsinaState {

    protected void acaoInvalida() {
        System.out.println(">>> Ação inválida para o estado " + getStatus() + ".");
    }
    
    @Override
    public void verificarCondicoes(UsinaNuclear usina) {
        
    }

    @Override
    public void iniciar(UsinaNuclear usina) {
        acaoInvalida();
    }

    @Override
    public void desligar(UsinaNuclear usina) {
        acaoInvalida();
    }

    @Override
    public void entrarManutencao(UsinaNuclear usina) {
        acaoInvalida();
    }

    @Override
    public void sairManutencao(UsinaNuclear usina) {
        acaoInvalida();
    }
}