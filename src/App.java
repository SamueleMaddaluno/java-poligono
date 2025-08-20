import Interfaccia.Poligono;
import Interfaccia.Quadrato;
import Interfaccia.Rettangolo;
import Interfaccia.Triangolo;

public class App {
    public static void main(String[] args) throws Exception {
        Poligono pol = new Quadrato(10);
        Poligono pol2 = new Triangolo(5, 5);
        Poligono pol3 = new Rettangolo(12, 20);

        System.out.println(pol.calcolaArea());
        System.out.println(pol.calcolaPerimetro());
        System.out.println(pol2.calcolaPerimetro());
        System.out.println(pol2.calcolaArea());
        System.out.println(pol3.calcolaArea());
        System.out.println(pol3.calcolaPerimetro());

    }
}




// Nome repo: java-poligono
// nome progetto: java-poligono
// Creare un’interfaccia Poligono con due metodi: calcolaPerimetro() e calcolaArea().
// Creare almeno due classi concrete che rappresentano dei poligoni e che implementano l’interfaccia. Ogni classe può avere un insieme di propri attributi e anche altri metodi oltre a quelli dell’interfaccia.
// Creare una classe Main di test in cui generare delle istanze dei poligoni