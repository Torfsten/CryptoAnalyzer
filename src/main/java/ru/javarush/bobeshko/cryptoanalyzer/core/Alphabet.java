package ru.javarush.bobeshko.cryptoanalyzer.core;


import java.util.Arrays;

public class Alphabet {

    public static final char[] ALPHABET;

    static {
        final String RUS = "ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ";
        final String SYMBOLS = "~!@#$%^&*()_+-={}[]|\\:;\"'<>.,?/ `§±£¥©®\n\r";
        final String NUMBERS = "0123456789";
        ALPHABET = (RUS + RUS.toLowerCase() + SYMBOLS + NUMBERS).toCharArray();
        Arrays.sort(ALPHABET);
    }

    private Alphabet() {}
}
