package ua.edu.kibit;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class FileService {
    private static final String INVALID_FILE_NAME_MESSAGE = "fileName must be a valid file name";

    private final Path rootDirectory;

    public FileService(Path rootDirectory) {
        this.rootDirectory = Objects.requireNonNull(rootDirectory, "rootDirectory must not be null");
    }

    public boolean fileExists(String fileName) {
        validateFileName(fileName);
        return Files.exists(rootDirectory.resolve(fileName));
    }

    private void validateFileName(String fileName) {
        if (fileName == null
                || fileName.isBlank()
                || fileName.equals(".")
                || fileName.equals("..")
                || fileName.contains("/")
                || fileName.contains("\\")) {
            throw new IllegalArgumentException(INVALID_FILE_NAME_MESSAGE);
        }
    }
}
