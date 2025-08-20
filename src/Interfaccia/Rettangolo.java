package Interfaccia;

public class Rettangolo implements Poligono{
    private double base;
    private double altezza;
    private double area;
    private double perimetro;

    public Rettangolo(double base,double altezza){
        this.base=base;
        this.altezza=altezza;
    }

    @Override
    public double calcolaArea(){
        return area= base*altezza;
    }

    public double calcolaPerimetro(){
        return perimetro=2*(base+altezza);
    }


}
