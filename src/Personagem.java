public class Personagem {
    private String nome;
    private String classe;
    private int nivel;
    private boolean temMontariaVoadora;
    private boolean companheiroGabi;
    private boolean companheiroGigi;

    // O construtor agora é PRIVADO.
    // Ninguém consegue dar "new Personagem(...)" fora desta classe.
    private Personagem() {}

    public String getNome() { return nome; }

    // Esta é a "ferramenta" (Builder) que monta o personagem por partes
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

        // No final, este método entrega o personagem pronto
        public Personagem build() {
            return p;
        }
    }

    public void atacar() {
        System.out.println(nome + " ataca!");
    }
}