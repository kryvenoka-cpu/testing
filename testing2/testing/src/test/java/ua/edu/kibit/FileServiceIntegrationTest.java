package ua.edu.kibit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class FileServiceIntegrationTest {
    private static final String INVALID_FILE_NAME_MESSAGE = "fileName must be a valid file name";

    @TempDir
    Path tempDir;

    @ParameterizedTest(name = "invalid fileName: ''{0}''")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "..", "../secret.txt", "folder/file.txt"})
    void fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName) {
        // Arrange
        FileService fileService = new FileService(tempDir);

        // Act
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> fileService.fileExists(fileName)
        );

        // Assert
        assertEquals(INVALID_FILE_NAME_MESSAGE, exception.getMessage());
    }

    @Test
    void fileExists_whenFileExists_thenReturnTrue() throws IOException {
        // Arrange
        Path existingFile = tempDir.resolve("existing-file.txt");
        Files.writeString(existingFile, "integration test data");
        FileService fileService = new FileService(tempDir);

        // Act
        boolean result = fileService.fileExists("existing-file.txt");

        // Assert
        assertTrue(result);
    }

    @Test
    void fileExists_whenFileDoesNotExist_thenReturnFalse() {
        // Arrange
        FileService fileService = new FileService(tempDir);

        // Act
        boolean result = fileService.fileExists("missing-file.txt");

        // Assert
        assertFalse(result);
    }
}
