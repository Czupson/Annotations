package org.example.lombok;

import lombok.ToString;

@ToString(onlyExplicitlyIncluded = true)
public class Konto {
    @ToString.Include
    private String login;

    @ToString.Exclude
    private String password;

    public Konto(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
