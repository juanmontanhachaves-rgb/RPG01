public class Personagem {
    private String nome;
    private String classe;
    private int nivel;
    private boolean temMontariaVoadora;
    private boolean companheiroGabi;
    private boolean companheiroGigi;

    // Missão 7: O estado inicial sempre será "Vivo"
    private EstadoPersonagem estadoAtual = new EstadoVivo();

    private Personagem() {}

    public String getNome() { return nome; }

    // Método para mudar o estado (Ex: de Vivo para Morto ou Atordoado)
    public void setEstado(EstadoPersonagem novoEstado) {
        this.estadoAtual = novoEstado;
    }

    // Missão 7: O ataque agora é delegado para o objeto de estado
    public void atacar() {
        estadoAtual.atacar(this.nome);
    }

    // Missão 2: Sua ferramenta Builder continua aqui firme e forte
    public static class Builder {
        private Personagem p = new Personagem();

        public Builder comNome(String nome) {
            p.nome = nome;
            return this;
        }
        public Builder comClasse(String classe) {
            p.classe = classe;
            return this;
        }
        public Builder comNivel(int nivel) {
            p.nivel = nivel;
            return this;
        }
        public Builder comMontaria() {
            p.temMontariaVoadora = true;
            return this;
        }

        public Personagem build() {
            return p;
        }
    }
}