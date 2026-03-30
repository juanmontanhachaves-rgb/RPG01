import java.util.ArrayList;
import java.util.List;

public class MotorDeCombate {
    // Missão 6: Lista de observadores (Observer)
    private List<MorteObserver> observadores = new ArrayList<>();

    public void adicionarObservador(MorteObserver obs) {
        observadores.add(obs);
    }

    // Missão 5: Padrão Strategy - O cálculo de dano não tem mais IFs
    public double calcularDanoBase(EstrategiaDano estrategia, double poderDeAtaque) {
        return estrategia.calcular(poderDeAtaque);
    }

    // Missão 6: Padrão Observer - Apenas avisa que a morte ocorreu
    public void processarMorte(Personagem personagem) {
        System.out.println("O personagem " + personagem.getNome() + " morreu!");
        for (MorteObserver obs : observadores) {
            obs.aoMorrer();
        }
    }
}