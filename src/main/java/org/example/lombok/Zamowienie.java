package org.example.lombok;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Zamowienie {
    @NonNull
    private String numer;
    private String opis;
    private final double kwota;
}
