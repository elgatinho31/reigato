import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloTest {

    @Test
    void greetingSaysWhoItsFrom() {
        assertEquals("Hello gatoREI, I am farigato", Hello.greeting());
    }
}
