package org.example.lombok;

import lombok.Builder;
import lombok.ToString;

@Builder
@ToString
public class Komputer {
    private String procesor;
    private int ram;
    private String dysk;
}
