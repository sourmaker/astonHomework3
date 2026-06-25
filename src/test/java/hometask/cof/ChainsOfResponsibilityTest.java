package hometask.cof;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ChainsOfResponsibilityTest {
    Handler handler;
    Handler nextHandler;

    @BeforeEach
    void setUp() {
        handler = new LessThreeCharacterWord();
        nextHandler = mock(LessThreeCharacterWord.class);
        handler.setNext(nextHandler);
    }

    @Test
    @DisplayName("No next handler for string length = 2")
    void whenStringLength2ThenNoNextHandler() {
        String str = "Mo";

        handler.handleRequest(str);

        verify(nextHandler, times(0)).handleRequest(str);
    }

    @Test
    void whenStringLengthMoreThen3ThenNextHandler() {
        String str = "Alex";

        handler.handleRequest(str);

        verify(nextHandler, times(1)).handleRequest(str);
    }

}