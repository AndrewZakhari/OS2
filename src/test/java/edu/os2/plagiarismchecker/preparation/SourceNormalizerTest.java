package edu.os2.plagiarismchecker.preparation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** OWNER: Ameer — tests for {@link SourceNormalizer}. */
class SourceNormalizerTest {

    @Test
    void removesCommentsBlankLinesAndExtraSpaces() {
        String raw = "  // header comment\n\npublic   class   Foo { \n"
                + " /* block\n    comment */\n int x = 1;   \n}  ";

        assertEquals("public class Foo { int x = 1; }", new SourceNormalizer().normalize(raw));
    }

    @Test
    void keepsCommentLikeTextInsideStringLiterals() {
        String raw = "String s = \"http://example/*path*/\";\n"
                + "char c = '/'; // trailing comment\nint x = 1;";

        assertEquals("String s = \"http://example/*path*/\"; char c = '/'; int x = 1;",
                new SourceNormalizer().normalize(raw));
    }

    @Test
    void keepsCommentLikeTextInsideTextBlockAndEscapedQuotes() {
        String raw = "String s = \"\"\"line // keep /* this */\"\"\";\n// remove me\nint x = 1;";

        assertEquals("String s = \"\"\"line // keep /* this */\"\"\"; int x = 1;",
                new SourceNormalizer().normalize(raw));
        assertEquals("String s = \"a\\\"b // keep\"; int x = 1;",
                new SourceNormalizer().normalize(
                        "String s = \"a\\\"b // keep\"; // drop\nint x = 1;"));
    }

    @Test
    void returnsEmptyStringForEmptyNullOrCommentOnlySource() {
        SourceNormalizer normalizer = new SourceNormalizer();

        assertEquals("", normalizer.normalize(""));
        assertEquals("", normalizer.normalize(null));
        assertEquals("", normalizer.normalize("// only a line comment\n/* and a block */"));
    }
}
