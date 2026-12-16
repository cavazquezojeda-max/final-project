package org.carlos.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class UtilTest {
    @Test
    void toTitleCase_mixedCase() {
        assertEquals("Yi Wang", Util.toTitleCase("yI wANG"));
    }

    @Test
    void toTitleCase_manyWords() {
        assertEquals("Computer Science And Math", Util.toTitleCase("computer science and math"));
    }

    @Test
    void toTitleCase_emptyString() {
        assertEquals("", Util.toTitleCase(""));
    }

    @Test
    void toTitleCase_null() {
        assertNull(Util.toTitleCase(null));
    }
}
