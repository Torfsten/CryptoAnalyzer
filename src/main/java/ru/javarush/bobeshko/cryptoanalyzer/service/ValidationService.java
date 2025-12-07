package ru.javarush.bobeshko.cryptoanalyzer.service;

import ru.javarush.bobeshko.cryptoanalyzer.core.Alphabet;
import ru.javarush.bobeshko.cryptoanalyzer.exception.CryptoAnalyzerException;

import java.util.Arrays;


public class ValidationService {

    public void validateTextForEncodingDecoding(String text) throws CryptoAnalyzerException {
        if (text == null || text.trim().isEmpty()) {
            throw new CryptoAnalyzerException("Текст для кодирования не может быть пустым");
        }

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Arrays.binarySearch(Alphabet.ALPHABET, c) < 0) {
                throw new CryptoAnalyzerException(String.format("Неподдерживаемый символ %c в позиции %d", c, (i + 1)));
            }
        }
    }
}
