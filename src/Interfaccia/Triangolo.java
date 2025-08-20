package Interfaccia;

public class Triangolo implements Poligono{

    private double base;
    private double altezza;
    private double perimetro;
    private double area;

    public Triangolo(double base,double altezza) {
        this.altezza=altezza;
        this.base=base;

    }

    @Override 

    public double calcolaArea(){
        return area=(base+altezza)/2;
    }

    public double calcolaPerimetro(){
        return perimetro = base*3;
    }
}
