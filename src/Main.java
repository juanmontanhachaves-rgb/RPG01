public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Masmorra ---");
        // Missão 4: Usando a Fachada para simplificar tudo
        iniciarMasmorraFacade("Caverna do Dragão");
    }

    // Padrão Facade: Um único método que organiza os serviços complexos
    public static void iniciarMasmorraFacade(String nomeCenario) {
        new MotorDeAudio().tocarMusica("boss_theme.mp3");
        new CarregadorDeCenario().carregar(nomeCenario);
        new GeradorDeMonstros().invocar(10);
    }
}