import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testAddNumbers() {
        App app = new App();
        int result = app.addNumbers(3, 4);
        assertEquals(7, result, "3 + 4 should equal 7");
    }
}

