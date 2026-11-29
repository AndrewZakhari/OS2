package edu.os2.plagiarismchecker.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** OWNER: Andrew. */
class JavaKeywordsTest {

    @Test
    void recognizesJavaKeywordsAndLiterals() {
        assertTrue(JavaKeywords.isKeyword("class"));
        assertTrue(JavaKeywords.isKeyword("public"));
        assertTrue(JavaKeywords.isKeyword("int"));
        assertTrue(JavaKeywords.isKeyword("true"));
        assertTrue(JavaKeywords.isKeyword("null"));
        assertTrue(JavaKeywords.isKeyword("record"));
    }

    @Test
    void rejectsIdentifiersAndNull() {
        assertFalse(JavaKeywords.isKeyword("myVariable"));
        assertFalse(JavaKeywords.isKeyword("print"));
        assertFalse(JavaKeywords.isKeyword(null));
    }
}
