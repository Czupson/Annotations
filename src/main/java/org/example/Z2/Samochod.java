package org.example.Z2;

public class Samochod extends Pojazd {

    @Override
    public String opis(){
        return "To jest samochód";
    }

    @Override
    @Deprecated(since = "1.0", forRemoval = true)
    public void staraMetoda(){
        System.out.println("stara");
    }
    public void nowaMetoda(){
        System.out.println("Nowa");
    }
}
