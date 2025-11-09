package questao2;

import java.util.HashMap;


public class LegadoBancarioAdapter implements ProcessadorTransacoes {

    
    private SistemaBancarioLegado legado;

    public LegadoBancarioAdapter(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    
    @Override
    public RespostaAutorizacao autorizar(String cartao, double valor, String moeda) {
        
        
        HashMap<String, Object> parametrosLegados = new HashMap<>();
        parametrosLegados.put("cartao_numero", cartao);
        parametrosLegados.put("valor_total", valor);
        
        
        parametrosLegados.put("codigo_moeda", this.encodeCurrency(moeda));
        
        
        parametrosLegados.put("id_terminal", "TERM_CENTRAL_01");

    
        HashMap<String, String> respostaLegada = this.legado.processarTransacao(parametrosLegados);

      
        return this.translateResponse(respostaLegada);
    }

    
    private int encodeCurrency(String moeda) {
        switch (moeda.toUpperCase()) {
            case "USD": return 1;
            case "EUR": return 2;
            case "BRL": return 3;
            default: return 0; // Moeda desconhecida
        }
    }

    
    private RespostaAutorizacao translateResponse(HashMap<String, String> respostaLegada) {
        String statusCode = respostaLegada.get("status_code");
        
        if ("200".equals(statusCode)) {
            String id = respostaLegada.get("id_transacao_legada");
            return new RespostaAutorizacao(id, true, "Transação Aprovada");
        } else {
            String erro = respostaLegada.get("erro");
            return new RespostaAutorizacao(null, false, "Transação Rejeitada: " + erro);
        }
    }
}