package edu.os2.plagiarismchecker.preparation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** OWNER: Ameer — tests for {@link IdentifierReplacer}. */
class IdentifierReplacerTest {

    @Test
    void replacesOnlyNonKeywordIdentifiers() {
        IdentifierReplacer replacer = new IdentifierReplacer();

        assertEquals("public class ID { int ID = 0xFFL; double ID = 1e-3; }",
                replacer.replaceIdentifiers(
                        "public class Foo { int bar = 0xFFL; double d = 1e-3; }"));
        assertEquals("ID ID = \"http://site/*x*/\"; char ID = '/'; boolean ID = true;",
                replacer.replaceIdentifiers(
                        "String s = \"http://site/*x*/\"; char c = '/'; boolean ok = true;"));
        assertEquals("ID ID = \"\"\"line // keep\"\"\"; char ID = '\\'';",
                replacer.replaceIdentifiers("String s = \"\"\"line // keep\"\"\"; char c = '\\'';"));
        assertEquals("", replacer.replaceIdentifiers(null));
    }

    @Test
    void differentNamesYieldSameReplacedSource() {
        SourceNormalizer normalizer = new SourceNormalizer();
        IdentifierReplacer replacer = new IdentifierReplacer();
        String first = "public class Alpha { int firstValue = 1; return firstValue; }";
        String second = "public class Beta  { int secondValue = 1; return secondValue; }";

        assertEquals("public class ID { int ID = 1; return ID; }",
                replacer.replaceIdentifiers(normalizer.normalize(first)));
        assertEquals(replacer.replaceIdentifiers(normalizer.normalize(first)),
                replacer.replaceIdentifiers(normalizer.normalize(second)));
    }
}
