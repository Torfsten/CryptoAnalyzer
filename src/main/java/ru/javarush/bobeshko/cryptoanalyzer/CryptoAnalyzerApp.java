package ru.javarush.bobeshko.cryptoanalyzer;

import ru.javarush.bobeshko.cryptoanalyzer.core.Alphabet;
import ru.javarush.bobeshko.cryptoanalyzer.core.Cipher;
import ru.javarush.bobeshko.cryptoanalyzer.exception.CryptoAnalyzerException;
import ru.javarush.bobeshko.cryptoanalyzer.exception.FileProcessingException;
import ru.javarush.bobeshko.cryptoanalyzer.model.ProcessingResult;
import ru.javarush.bobeshko.cryptoanalyzer.service.FileService;
import ru.javarush.bobeshko.cryptoanalyzer.service.ValidationService;

import java.util.Arrays;
import java.util.Scanner;

public class CryptoAnalyzerApp {

    private boolean isRun = true;

    private final Cipher cipher = new Cipher(Alphabet.ALPHABET, new ValidationService());
    private final FileService fileService = new FileService();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        printWelcomeMessage();

        while (isRun) {
            showMainMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> processEncodeFile();
                case "2" -> processDecodeFile();
                case "3" -> showAlphabetInfo();
                case "0" -> {
                    System.out.println("\nАве мне! Прощай...");
                    isRun = false;
                }
                default -> System.out.println("Выберите корректный пункт меню");
            }
        }
    }

    private void printWelcomeMessage() {
        System.out.println("Аве, Цезарь! По шифруем?");

    }

    private void showMainMenu() {
        System.out.print("""
                
                Главное меню:
                1. Зашифровать файл.
                2. Расшифровать файл.
                3. Справка.
                0. Выход
                Выберите действие:""");
    }

    private void processEncodeFile() {
        System.out.println("\nШифрование файла:");

        try {
            String inputFile = getInputFilePath();
            String outputFile = getOutputFilePath();
            int encryptionKey = getEncryptionKey();

            String context = fileService.readFile(inputFile);
            ProcessingResult result = cipher.encrypt(context, encryptionKey);
            fileService.writeFile(result.getResult(), outputFile);

            displaySuccessResult(result, inputFile, outputFile);
        } catch (FileProcessingException | CryptoAnalyzerException e) {
            displayError(e.getMessage());
        }
    }

    private void processDecodeFile() {
        System.out.println("\nРасшифровка файла:");

        try {
            String inputFile = getInputFilePath();
            String outputFile = getOutputFilePath();
            int encryptionKey = getEncryptionKey();

            String context = fileService.readFile(inputFile);
            ProcessingResult result = cipher.decrypt(context, encryptionKey);
            fileService.writeFile(result.getResult(), outputFile);

            displaySuccessResult(result, inputFile, outputFile);
        } catch (FileProcessingException | CryptoAnalyzerException e) {
            displayError(e.getMessage());
        }
    }

    private String getInputFilePath() {
        System.out.print("Введите путь к файлу, который необходимо зашифровать/расшифровать: ");
        return scanner.nextLine();
    }

    private String getOutputFilePath() {
        System.out.print("Введите путь к файлу, в который необходимо сохранить результат: ");
        return scanner.nextLine();
    }

    private int getEncryptionKey() {
        while (true) {
            try {
                System.out.print("Введите ключ шифрования (целочисленное значение): ");
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        }

    }

    private void displaySuccessResult(ProcessingResult result, String inputFile, String outputFile) {
        if (result.isSuccess()) {
            System.out.printf("""
                    %s
                    
                    Текст из файла %s:
                    %s
                    
                    Результат сохранён в файл %s:
                    %s
                    """,result.getMessage(), inputFile, result.getInputPreview(), outputFile, result.getOutputPreview());
        }
    }

    private void displayError(String message) {
        System.out.println(message);
    }

    private void showAlphabetInfo() {
        System.out.print("""
                Данное приложение производит шифрование/дешифрование файлов по алгоритму "Шифр Цезаря".
                Для шифрования доступны следующие символы:
                """);
        System.out.println(Arrays.toString(Alphabet.ALPHABET));
    }
}
