package edu.os2.plagiarismchecker.preparation;

import java.util.ArrayList;
import java.util.List;

/** Splits prepared source into ordered tokens. OWNER: Ameer. */
public final class Tokenizer {

    /** Tokenize in source order; literals stay whole, other symbols become single-char tokens. */
    public List<String> tokenize(String source) {
        if (source == null || source.isEmpty()) {
            return List.of();
        }

        List<String> tokens = new ArrayList<>();
        int index = 0;
        while (index < source.length()) {
            char current = source.charAt(index);
            if (Character.isWhitespace(current)) {
                index++;
                continue;
            }
            if (current == '"' && index + 2 < source.length()
                    && source.charAt(index + 1) == '"'
                    && source.charAt(index + 2) == '"') {
                index = readLiteral(source, tokens, index, true);
                continue;
            }
            if (current == '"' || current == '\'') {
                index = readLiteral(source, tokens, index, false);
                continue;
            }
            if (Character.isJavaIdentifierStart(current)) {
                int start = index++;
                while (index < source.length()
                        && Character.isJavaIdentifierPart(source.charAt(index))) {
                    index++;
                }
                tokens.add(source.substring(start, index));
                continue;
            }
            if (Character.isDigit(current)) {
                int start = index;
                index = scanNumberEnd(source, index);
                tokens.add(source.substring(start, index));
                continue;
            }
            tokens.add(String.valueOf(current));
            index++;
        }
        return List.copyOf(tokens);
    }

    /** Add one quoted literal to the token list and return the index after it. */
    private int readLiteral(String source, List<String> tokens, int start, boolean textBlock) {
        String opening = textBlock ? "\"\"\"" : String.valueOf(source.charAt(start));
        StringBuilder literal = new StringBuilder(opening);
        int index = start + opening.length();
        while (index < source.length()) {
            char literalChar = source.charAt(index++);
            literal.append(literalChar);
            if (literalChar == '\\' && index < source.length()) {
                literal.append(source.charAt(index++));
            } else if (literalChar == opening.charAt(0)
                    && (!textBlock || (index + 1 < source.length()
                    && source.charAt(index) == '"' && source.charAt(index + 1) == '"'))) {
                if (textBlock) {
                    literal.append("\"\"");
                    index += 2;
                }
                break;
            }
        }
        tokens.add(literal.toString());
        return index;
    }

    /** Return the end index of a numeric literal. */
    private int scanNumberEnd(String source, int start) {
        int index = start + 1;
        while (index < source.length()) {
            char digit = source.charAt(index);
            if (Character.isJavaIdentifierPart(digit) || digit == '.') {
                index++;
            } else if ((digit == '+' || digit == '-')
                    && isExponentMarker(source.charAt(index - 1))) {
                index++;
            } else {
                break;
            }
        }
        return index;
    }

    /** True for decimal or hexadecimal exponent markers. */
    private boolean isExponentMarker(char digit) {
        return digit == 'e' || digit == 'E' || digit == 'p' || digit == 'P';
    }
}
