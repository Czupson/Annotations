package org.example.lombok;

import lombok.ToString;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@ToString
public class Programista extends OsobaBazowa {
    private String jezyk;
}
