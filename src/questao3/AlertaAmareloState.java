package questao3;

public class AlertaAmareloState extends BaseState {
    

    @Override
    public String getStatus() {
        return "ALERTA_AMARELO";
    }

    @Override
    public void verificarCondicoes(UsinaNuclear usina) {
        
        if (usina.getTemperatura() > 400) {
            System.out.println("PERIGO: Temperatura > 400°C!");
          
            usina.setEstado(new AlertaVermelhoState());
        
       
        } else if (usina.getTemperatura() <= 300) {
            System.out.println("INFO: Temperatura estabilizada. Retornando à operação normal.");
            usina.setEstado(new OperacaoNormalState());
        }
    }
}
