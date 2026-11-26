package edu.os2.plagiarismchecker.util;

import java.util.Set;

/**
 * Single source of truth for Java keywords/literals.
 *
 * <p>OWNER: Andrew. Ameer's {@code IdentifierReplacer} must treat every token in this set as a
 * keyword (keep it) and every other identifier as replaceable (turn it into {@code ID}).</p>
 */
public final class JavaKeywords {

    /** Java reserved keywords plus the literals true/false/null and the reserved underscore. */
    public static final Set<String> KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
            "class", "const", "continue", "default", "do", "double", "else", "enum",
            "extends", "final", "finally", "float", "for", "goto", "if", "implements",
            "import", "instanceof", "int", "interface", "long", "native", "new", "package",
            "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient",
            "try", "void", "volatile", "while", "record", "sealed", "permits", "var",
            "yield", "non-sealed", "true", "false", "null", "_"
    );

    private JavaKeywords() {
        // utility class
    }

    /** Convenience helper; equivalent to {@code KEYWORDS.contains(token)}. */
    public static boolean isKeyword(String token) {
        // OWNER: Andrew — TODO(Andrew): implement (one-liner delegating to KEYWORDS).
        throw new UnsupportedOperationException("TODO(Andrew): implement JavaKeywords.isKeyword()");
    }
}
