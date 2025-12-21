package ru.javarush.bobeshko.cryptoanalyzer.core;

import ru.javarush.bobeshko.cryptoanalyzer.exception.CryptoAnalyzerException;
import ru.javarush.bobeshko.cryptoanalyzer.model.ProcessingResult;
import ru.javarush.bobeshko.cryptoanalyzer.service.ValidationService;

import java.util.Arrays;

public class Cipher {

    private final char[] alphabet;
    private final ValidationService validationService;

    public Cipher(char[] alphabet, ValidationService validationService) {
        this.alphabet = alphabet;
        this.validationService = validationService;
    }

    public ProcessingResult encrypt(String text, int shift) throws CryptoAnalyzerException {
        validationService.validateTextForEncodingDecoding(text);

        char[] textArray = text.trim().toCharArray();

        for (int i = 0; i < textArray.length; i++) {
            char c = textArray[i];
            int searchCharPosition = Arrays.binarySearch(alphabet, c);
            int shiftCharPosition = searchCharPosition + shift >= alphabet.length ? searchCharPosition + shift - alphabet.length : searchCharPosition + shift;
            textArray[i] = alphabet[shiftCharPosition];
        }

        String result = new String(textArray);

        return new ProcessingResult(true, result, "Текст успешно закодирован!", getPreview(text), getPreview(result));
    }

    public ProcessingResult decrypt(String encryptedText, int shift) throws CryptoAnalyzerException {
        validationService.validateTextForEncodingDecoding(encryptedText);

        char[] textArray = encryptedText.trim().toCharArray();

        for (int i = 0; i < textArray.length; i++) {
            char c = textArray[i];
            int searchCharPosition = Arrays.binarySearch(alphabet, c);
            int shiftCharPosition = searchCharPosition - shift < 0 ? alphabet.length + (searchCharPosition - shift) : searchCharPosition - shift;
            textArray[i] = alphabet[shiftCharPosition];
        }

        String result = new String(textArray);

        return new ProcessingResult(true, result, "Текст успешно расшифрован!", getPreview(encryptedText), getPreview(result));
    }

    public String getPreview(String text) {
        if (text.length() <= 100) {
            return text;
        }
        return text.substring(0, 97) + "...";
    }
}
