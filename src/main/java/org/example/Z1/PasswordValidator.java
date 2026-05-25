package org.example.Z1;

import java.lang.reflect.Field;

public class PasswordValidator {
    public static boolean validate(Object object) {
        Field[] fields = object.getClass().getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(PasswordValidation.class)) {
                PasswordValidation annotation =
                        field.getAnnotation(PasswordValidation.class);
                field.setAccessible(true);

                try{
                    Object value = field.get(object);

                    if(!(value instanceof String)) {
                        return false;
                    }
                    String password = (String) value;

                    if (password.length() < annotation.minLength()) {
                        return false;
                    }

                    if (annotation.requireDigit()){
                        boolean hasDigit = false;

                        for (char c : password.toCharArray()) {
                            if (Character.isDigit(c)) {
                                hasDigit = true;
                                break;
                            }
                        }
                        if (!hasDigit) {
                            return false;
                        }
                    }
                    if (annotation.requireSpecialChar()){
                        boolean hasSpecial = false;

                        for (char c : password.toCharArray()) {
                            if (!Character.isLetterOrDigit(c)) {
                                hasSpecial = true;
                                break;
                            }
                        }
                        if (!hasSpecial) {
                            return false;
                        }
                    }
                }catch (IllegalAccessException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        }
        return true;
    }
}
