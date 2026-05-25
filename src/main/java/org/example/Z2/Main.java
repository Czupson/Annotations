package org.example.Z2;

public class Main {
    public static void main(String[] args) {
        Pojazd pojazd = new Pojazd();
        Samochod samochod = new Samochod();

        System.out.println(pojazd.opis());
        System.out.println(samochod.opis());

        pojazd.staraMetoda();
        samochod.staraMetoda();
        samochod.nowaMetoda();

        Obliczenie add = (a, b) -> a + b;
        Obliczenie multiply = (a, b) -> a * b;

        System.out.println(" 5 + 3 = " + add.wykonaj(5,3));
        System.out.println("5 * 3 = " + multiply.wykonaj(5,3));
    }
}
