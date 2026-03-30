// Interface que o nosso jogo prefere usar
interface AlvoGuilda {
    void adicionarMembro(String nome);
}

public class SistemaGuildaAPI implements AlvoGuilda {

    // Método antigo que o professor deixou no arquivo
    public void addPlayerToGuildLegacy(String serverName, String playerName) {
        System.out.println("[API Antiga] " + playerName + " adicionado à guilda no servidor " + serverName);
    }

    // Missão 3: O nosso "Adaptador" que traduz o comando
    @Override
    public void adicionarMembro(String nome) {
        // Ele já passa o servidor "Rio de Janeiro" automaticamente
        addPlayerToGuildLegacy("Rio de Janeiro", nome);
    }
}