package questao3;

public class UsinaNuclear {

    private UsinaState estadoAtual;

    // Dados dos sensores (o "contexto complexo")
    private int temperatura;
    private int pressao;
    private boolean sistemaResfriamentoOK;

    public UsinaNuclear() {
        // Estado inicial
        this.estadoAtual = new DesligadaState();
        this.temperatura = 0;
        this.pressao = 0;
        this.sistemaResfriamentoOK = true;
        System.out.println("Usina criada. Estado: " + getStatus());
    }
    
    // ---
    // Métodos de Ação (Delegam para o Estado)
    // ---

    public void iniciar() {
        this.estadoAtual.iniciar(this);
    }
    
    public void desligar() {
        this.estadoAtual.desligar(this);
    }
    
    public void entrarManutencao() {
        this.estadoAtual.entrarManutencao(this);
    }

    public void sairManutencao() {
        this.estadoAtual.sairManutencao(this);
    }

    // ---
    // Métodos de Sensores (Atualizam dados e disparam verificações)
    // ---

    /**
     * Simula a mudança de temperatura e notifica o estado atual.
     */
    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
        System.out.println("[SENSOR] Temperatura alterada para: " + temperatura + "°C");
        // Decisão de Design: Notifica o estado sobre a mudança para
        // que ele possa decidir se deve transicionar.
        this.estadoAtual.verificarCondicoes(this);
    }

    /**
     * Simula a falha do sistema de resfriamento e notifica o estado.
     */
    public void falharSistemaResfriamento() {
        this.sistemaResfriamentoOK = false;
        System.out.println("[SENSOR] ALERTA! Sistema de resfriamento FALHOU.");
        this.estadoAtual.verificarCondicoes(this);
    }

    public void consertarSistemaResfriamento() {
        this.sistemaResfriamentoOK = true;
        System.out.println("[SENSOR] Sistema de resfriamento consertado.");
        this.estadoAtual.verificarCondicoes(this);
    }

    // ---
    // Getters e Setters Internos
    // ---
    
    /**
     * Método interno (package-private) usado pelos Estados
     * para transicionar a Usina para um novo estado.
     */
    void setEstado(UsinaState novoEstado) {
        this.estadoAtual = novoEstado;
        System.out.println("----------------------------------------");
        System.out.println("TRANSIÇÃO DE ESTADO -> " + this.estadoAtual.getStatus());
        System.out.println("----------------------------------------");
    }

    public String getStatus() {
        return this.estadoAtual.getStatus();
    }
    
    public int getTemperatura() {
        return temperatura;
    }

    public boolean isSistemaResfriamentoOK() {
        return sistemaResfriamentoOK;
    }
}