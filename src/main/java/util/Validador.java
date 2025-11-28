package br.edu.ifrs.veranopolis.exemploorm.util;

import java.util.regex.Pattern;


public final class Validador {

    private Validador() { }

    private static final Pattern EMAIL = Pattern.compile(
            "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,63}$"
    );

    private static final Pattern PLACA = Pattern.compile(
            "(?i)^(?:[A-Z]{3}-?\\d{4}|[A-Z]{3}\\d[A-Z0-9]\\d{2})$"
    );

    private static final Pattern TELEFONE_BR = Pattern.compile(
            "^(?:\\+55\\s?)?(?:\\(?\\d{2}\\)?\\s?)?9?\\d{4}-?\\d{4}$"
    );

    public static boolean isEmail(String s) {
        return s != null && EMAIL.matcher(s.trim()).matches();
    }

    public static boolean isPlaca(String s) {
        return s != null && PLACA.matcher(s.trim().toUpperCase().replaceAll("\\s","")).matches();
    }

    public static boolean isTelefone(String s) {
        return s != null && TELEFONE_BR.matcher(s.trim()).matches();
    }

    public static String mensagemErroEmail() {
        return "Email inválido. Formato esperado: usuario@dominio.com";
    }

    public static String mensagemErroPlaca() {
        return "Placa inválida. Ex: ABC-1234 ou padrão Mercosul.";
    }

    public static String mensagemErroTelefone() {
        return "Telefone inválido. Ex: (11)99999-8877 ou +55 11 99999-8877.";
    }
}
