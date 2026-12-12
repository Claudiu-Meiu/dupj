package com.claudiumeiu.dupj;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class DupjAppTest {

    @Test
    void applicationStarts() {
        assertDoesNotThrow(() -> DupjApp.main(new String[] {}));
    }
}
