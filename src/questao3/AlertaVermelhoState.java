package questao3;

public class AlertaVermelhoState extends BaseState {
    
    @Override
    public String getStatus() {
        return "ALERTA_VERMELHO";
    }

    @Override
    public void verificarCondicoes(UsinaNuclear usina) {
        
        if (!usina.isSistemaResfriamentoOK()) {
            System.out.println("EMERGÊNCIA: Sistema de resfriamento falhou sob alerta vermelho!");
            usina.setEstado(new EmergenciaState());
        
        
        } else if (usina.getTemperatura() <= 400) {
            System.out.println("INFO: Temperatura baixou de 400°C. Retornando ao alerta amarelo.");
            usina.setEstado(new AlertaAmareloState());
        }
    }
}
