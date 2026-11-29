package edu.os2.plagiarismchecker.preparation;

import edu.os2.plagiarismchecker.util.Constants;
import edu.os2.plagiarismchecker.util.JavaKeywords;

/** Replaces non-keyword identifiers with ID. OWNER: Ameer. */
public final class IdentifierReplacer {

    /** Replace identifiers outside {@link JavaKeywords#KEYWORDS} with ID; keep numbers and literals. */
    public String replaceIdentifiers(String normalizedSource) {
        if (normalizedSource == null || normalizedSource.isEmpty()) {
            return "";
        }

        StringBuilder out = new StringBuilder(normalizedSource.length());
        int index = 0;
        while (index < normalizedSource.length()) {
            char current = normalizedSource.charAt(index);

            if (current == '"' && index + 2 < normalizedSource.length()
                    && normalizedSource.charAt(index + 1) == '"'
                    && normalizedSource.charAt(index + 2) == '"') {
                index = copyQuoted(normalizedSource, out, index, true);
                continue;
            }
            if (current == '"' || current == '\'') {
                index = copyQuoted(normalizedSource, out, index, false);
                continue;
            }
            if (Character.isJavaIdentifierStart(current)) {
                int start = index++;
                while (index < normalizedSource.length()
                        && Character.isJavaIdentifierPart(normalizedSource.charAt(index))) {
                    index++;
                }
                String identifier = normalizedSource.substring(start, index);
                out.append(JavaKeywords.KEYWORDS.contains(identifier)
                        ? identifier : Constants.IDENTIFIER_PLACEHOLDER);
                continue;
            }
            if (Character.isDigit(current)) {
                int start = index;
                index = scanNumberEnd(normalizedSource, index);
                out.append(normalizedSource, start, index);
                continue;
            }
            out.append(current);
            index++;
        }
        return out.toString();
    }

    /** Copy one quoted literal and return the index after it. */
    private int copyQuoted(String source, StringBuilder out, int start, boolean textBlock) {
        String opening = textBlock ? "\"\"\"" : String.valueOf(source.charAt(start));
        out.append(opening);
        int index = start + opening.length();
        while (index < source.length()) {
            char literalChar = source.charAt(index++);
            out.append(literalChar);
            if (literalChar == '\\' && index < source.length()) {
                out.append(source.charAt(index++));
            } else if (literalChar == opening.charAt(0)
                    && (!textBlock || (index + 1 < source.length()
                    && source.charAt(index) == '"' && source.charAt(index + 1) == '"'))) {
                if (textBlock) {
                    out.append("\"\"");
                    index += 2;
                }
                break;
            }
        }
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
