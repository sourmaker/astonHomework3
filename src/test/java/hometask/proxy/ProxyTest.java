package hometask.proxy;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {
    Files files;

    @BeforeEach
    void setUp() {
        files = new ProxyFiles();
    }

    @Test
    @DisplayName("Access to file root_password.png, not allowed")
    void whenAccessToFileNotAllowedThenException() {
        assertThrows(Exception.class, () -> files.getFile("root_password.png"));
    }

    @Test
    @DisplayName("Access to file allowed")
    void whenAccessToFileAllowedThenGetFile() {
        assertDoesNotThrow(() -> files.getFile("blank_file.txt"));
    }
}