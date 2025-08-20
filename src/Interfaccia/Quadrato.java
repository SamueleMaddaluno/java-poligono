package Interfaccia;

public class Quadrato implements Poligono{
    private double lato;
    private double perimetro;
    private double area;

    public Quadrato(double lato) {
        this.lato=lato;
    }

    @Override
    public double calcolaArea(){
        return area = lato*lato;
    }
    @Override
    public double calcolaPerimetro(){
        return perimetro = lato*4;
    }
}
