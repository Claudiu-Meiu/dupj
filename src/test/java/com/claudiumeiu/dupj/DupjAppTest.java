package com.claudiumeiu.dupj;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class DupjAppTest {

    @Test
    void missingCommand() {
        assertDoesNotThrow(() -> DupjApp.main(new String[] {}));
    }

    @Test
    void unknownCommand() {
        assertDoesNotThrow(() -> DupjApp.main(new String[] { "unknown" }));
    }

    @Test
    void helpCommand() {
        assertDoesNotThrow(() -> DupjApp.main(new String[] { "help" }));
    }
}
