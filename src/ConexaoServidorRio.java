public class ConexaoServidorRio {
    private static ConexaoServidorRio instancia;

    // Construtor privado: impede o 'new' fora daqui
    private ConexaoServidorRio() {
        System.out.println("[REDE] Nova conexão pesada estabelecida com o servidor do Rio de Janeiro...");
    }

    // Método que garante a instância única
    public static ConexaoServidorRio getInstance() {
        if (instancia == null) {
            instancia = new ConexaoServidorRio();
        }
        return instancia;
    }

    public void sincronizarDados() {
        System.out.println("Dados sincronizados com o banco de dados do servidor.");
    }
}