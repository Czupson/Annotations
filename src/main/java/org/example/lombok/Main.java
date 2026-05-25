package org.example.lombok;

public class Main {

    public static void main(String[] args) {

        Osoba osoba = new Osoba();
        osoba.setImie("Jan");
        osoba.setWiek(25);

        System.out.println("Imię: " + osoba.getImie());
        System.out.println(osoba);

        Produkt p1 = new Produkt("Laptop", 3000);
        Produkt p2 = new Produkt("Laptop", 3000);
        Produkt p3 = new Produkt("Monitor", 1500);

        System.out.println("p1 == p2 ? " + p1.equals(p2));
        System.out.println("p1 == p3 ? " + p1.equals(p3));

        Student student = new Student();
        System.out.println(student);

        Pracownik pracownik =
                new Pracownik("Adam", 30);

        System.out.println(pracownik);

        Zamowienie zamowienie =
                new Zamowienie("A001", 1500.0);

        System.out.println(zamowienie);


        Klient klient = new Klient();

        klient.setImie("Kasia");
        klient.setEmail("kasia@test.pl");

        System.out.println(klient);

        Punkt punkt = new Punkt(10, 20);

        System.out.println(punkt);
        System.out.println("X = " + punkt.getX());
        System.out.println("Y = " + punkt.getY());

        Komputer komputer = Komputer.builder()
                .procesor("Intel i7")
                .ram(16)
                .dysk("512GB SSD")
                .build();

        System.out.println(komputer);

        Telefon telefon1 = Telefon.nowyBuilder()
                .marka("Samsung")
                .pamiec(256)
                .utworz();

        Telefon telefon2 = telefon1.toBuilder()
                .pamiec(512)
                .utworz();

        System.out.println("Telefon 1: " + telefon1);
        System.out.println("Telefon 2: " + telefon2);

        Kurs kurs = Kurs.builder()
                .nazwa("Java")
                .uczestnik("Jan")
                .uczestnik("Anna")
                .uczestnik("Piotr")
                .build();

        System.out.println(kurs);

        Konto konto =
                new Konto("admin", "Haslo123");

        System.out.println(konto);

        Programista programista =
                Programista.builder()
                        .imie("Marek")
                        .jezyk("Java")
                        .build();

        System.out.println(programista);
    }
}