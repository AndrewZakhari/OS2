package edu.os2.plagiarismchecker.preparation;

import java.util.Arrays;
import java.util.stream.Collectors;

/** Removes comments and extra whitespace. OWNER: Ameer. */
public final class SourceNormalizer {

    /** Strip comments, blank lines and whitespace runs; keep comment-like text inside literals. */
    public String normalize(String rawSource) {
        if (rawSource == null || rawSource.isEmpty()) {
            return "";
        }

        StringBuilder out = new StringBuilder(rawSource.length());
        int index = 0;
        while (index < rawSource.length()) {
            char current = rawSource.charAt(index);

            if (current == '/' && index + 1 < rawSource.length()
                    && rawSource.charAt(index + 1) == '/') {
                index += 2;
                while (index < rawSource.length()
                        && rawSource.charAt(index) != '\n'
                        && rawSource.charAt(index) != '\r') {
                    index++;
                }
                out.append(' ');
                continue;
            }

            if (current == '/' && index + 1 < rawSource.length()
                    && rawSource.charAt(index + 1) == '*') {
                index += 2;
                while (index + 1 < rawSource.length()
                        && !(rawSource.charAt(index) == '*' && rawSource.charAt(index + 1) == '/')) {
                    char commentChar = rawSource.charAt(index++);
                    if (commentChar == '\n' || commentChar == '\r') {
                        out.append('\n');
                    }
                }
                if (index + 1 < rawSource.length()) {
                    index += 2;
                }
                out.append(' ');
                continue;
            }

            if (current == '"' && index + 2 < rawSource.length()
                    && rawSource.charAt(index + 1) == '"'
                    && rawSource.charAt(index + 2) == '"') {
                out.append("\"\"\"");
                index += 3;
                while (index < rawSource.length()) {
                    char literalChar = rawSource.charAt(index++);
                    out.append(literalChar);
                    if (literalChar == '\\' && index < rawSource.length()) {
                        out.append(rawSource.charAt(index++));
                    } else if (literalChar == '"' && index + 1 < rawSource.length()
                            && rawSource.charAt(index) == '"'
                            && rawSource.charAt(index + 1) == '"') {
                        out.append("\"\"");
                        index += 2;
                        break;
                    }
                }
                continue;
            }

            if (current == '"' || current == '\'') {
                char quote = current;
                out.append(quote);
                index++;
                while (index < rawSource.length()) {
                    char literalChar = rawSource.charAt(index++);
                    out.append(literalChar);
                    if (literalChar == '\\' && index < rawSource.length()) {
                        out.append(rawSource.charAt(index++));
                    } else if (literalChar == quote) {
                        break;
                    }
                }
                continue;
            }

            out.append(current);
            index++;
        }

        return Arrays.stream(out.toString().split("\\R"))
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .collect(Collectors.joining(" "))
                .replaceAll("\\s+", " ");
    }
}
