package questao2;

import java.util.HashMap;
import java.util.Map;


public class SistemaBancarioLegado {

    /**
     * O método legado que processa a transação.
     * @param parametros Um mapa de dados brutos.
     * @return Um mapa com o status da resposta.
     */
    public HashMap<String, String> processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("[LEGADO] Recebendo transação para processar com os seguintes parâmetros:");
        for (Map.Entry<String, Object> entry : parametros.entrySet()) {
            System.out.println("... " + entry.getKey() + ": " + entry.getValue());
        }

       
        boolean aprovada = (Double) parametros.get("valor_total") < 1000;
        
       
        HashMap<String, String> resposta = new HashMap<>();
        if (aprovada) {
            resposta.put("status_code", "200");
            resposta.put("id_transacao_legada", "LEGADO_T_98765");
        } else {
            resposta.put("status_code", "500");
            resposta.put("erro", "Limite excedido");
        }
        return resposta;
    }
}
