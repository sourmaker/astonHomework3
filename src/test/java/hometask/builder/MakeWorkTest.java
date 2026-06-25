package hometask.builder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MakeWorkTest {
    private Worker worker;
    private SausageBuilder sausageBuilder;

    @BeforeEach
    void setUp() {
        worker = new Worker();
        sausageBuilder = new SausageBuilder();
    }


    @Test
    @DisplayName("Smoked builder - smoked type")
    void whenSmokedSausageThenSausageTypeSmoked() {
        String expected = "SMOKED_SAUSAGE";
        worker.sausageSmoked(sausageBuilder);
        String result = sausageBuilder.getResult().getSausageType().toString();
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Count of pork in smoked sausage = 120")
    void whenSmokedSausageThenCountOfPork120() {
        int expected = 120;
        worker.sausageSmoked(sausageBuilder);
        int result = sausageBuilder.getResult().getPork();
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Name boiled sausage = students")
    void whenBoiledSausageThenSausageNameStudents() {
        String expected = "students";
        worker.sausageBoiled(sausageBuilder);
        String result = sausageBuilder.getResult().getName().toLowerCase();
        assertEquals(expected, result);
    }
}