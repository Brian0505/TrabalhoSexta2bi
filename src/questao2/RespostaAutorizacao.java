package questao2;

public class RespostaAutorizacao {
    private String idAutorizacao;
    private boolean aprovada;
    private String mensagem;

    public RespostaAutorizacao(String idAutorizacao, boolean aprovada, String mensagem) {
        this.idAutorizacao = idAutorizacao;
        this.aprovada = aprovada;
        this.mensagem = mensagem;
    }

    @Override
    public String toString() {
        return "RespostaAutorizacao [" +
                "idAutorizacao='" + idAutorizacao + '\'' +
                ", aprovada=" + aprovada +
                ", mensagem='" + mensagem + '\'' +
                ']';
    }
}