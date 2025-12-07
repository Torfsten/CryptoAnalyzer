package ru.javarush.bobeshko.cryptoanalyzer.exception;

public class CryptoAnalyzerException extends Exception{

    public CryptoAnalyzerException(String message) {
        super(message);
    }

    public CryptoAnalyzerException(String message, Throwable cause) {
        super(message, cause);
    }
}
