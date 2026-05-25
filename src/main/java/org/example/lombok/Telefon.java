package org.example.lombok;

import lombok.Builder;

@Builder(
        builderMethodName = "nowyBuilder",
        buildMethodName = "utworz",
        toBuilder = true
)
public class Telefon {
    private String marka;
    private int pamiec;
}
