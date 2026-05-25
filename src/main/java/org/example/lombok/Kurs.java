package org.example.lombok;

import lombok.Builder;
import lombok.Singular;
import lombok.ToString;

import java.util.List;

@Builder
@ToString
public class Kurs {
    private String nazwa;

    @Singular("uczestnik")
    private List<String> uczestnicy;
}
