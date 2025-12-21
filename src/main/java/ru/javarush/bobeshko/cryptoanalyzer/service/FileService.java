package ru.javarush.bobeshko.cryptoanalyzer.service;

import ru.javarush.bobeshko.cryptoanalyzer.exception.FileProcessingException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileService {

    public String readFile(String filePath) throws FileProcessingException {
        try {
            Path path = Path.of(filePath);
            if (!Files.exists(path)) {
                throw new FileProcessingException("Файл " + path.getFileName() + " не существует.");
            }

            if (!Files.isReadable(path)) {
                throw new FileProcessingException("Нет прав для чтения файла " + path.getFileName());
            }

            return Files.readString(path);

        } catch (IOException e) {
            throw new FileProcessingException("Ошибка чтения файла: " + e.getMessage(), e);
        }
    }

    public void writeFile(String content, String filePath) throws FileProcessingException {
        try {
            Path path = Path.of(filePath);
            Path parentDir = path.getParent();

            if (parentDir != null && !Files.exists(parentDir)) {
                Files.createDirectories(parentDir);
            }

            Files.writeString(path, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        } catch (IOException e) {
            throw new FileProcessingException("Ошибка записи файла: " + e.getMessage(), e);
        }
    }
}
