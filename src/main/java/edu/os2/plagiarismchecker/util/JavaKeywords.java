package edu.os2.plagiarismchecker.util;

import java.util.Set;

public final class JavaKeywords {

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

    }

    public static boolean isKeyword(String token) {
        return token != null && KEYWORDS.contains(token);
    }
}
