package org.example.Z1;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("Password123!");
        User user2 = new User("Password123");
        User user3 = new User("Pass!");
        User user4 = new User("MojeHaslo#2025");

        System.out.println(
                user1.getPassword() + " -> "
                + PasswordValidator.validate(user1));
        System.out.println(
                user2.getPassword() + " -> "
                        + PasswordValidator.validate(user2));

        System.out.println(
                user3.getPassword() + " -> "
                        + PasswordValidator.validate(user3));

        System.out.println(
                user4.getPassword() + " -> "
                        + PasswordValidator.validate(user4));
    }
}
