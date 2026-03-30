public class EstadoVivo implements EstadoPersonagem {
    @Override
    public void atacar(String nome) {
        System.out.println(nome + " ataca o inimigo com força total!");
    }
}
