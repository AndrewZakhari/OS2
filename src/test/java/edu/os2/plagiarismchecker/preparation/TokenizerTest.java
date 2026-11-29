package edu.os2.plagiarismchecker.preparation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import edu.os2.plagiarismchecker.exception.SubmissionReadException;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.Submission;

/** OWNER: Ameer — tests for {@link Tokenizer} and the full Phase 1 pipeline. */
class TokenizerTest {

    @TempDir
    Path tempDir;

    @Test
    void splitsWordsNumbersAndSymbolsInOrder() {
        Tokenizer tokenizer = new Tokenizer();

        assertEquals(List.of("int", "x", "=", "1", ";"), tokenizer.tokenize("int x=1;"));
        assertEquals(List.of("a", ".", "b", "(", "c", ")", "{", "d", "=", "1", ";", "}"),
                tokenizer.tokenize("a.b(c){ d=1; }"));
        assertEquals(List.of("\"// not a comment\""), tokenizer.tokenize("\"// not a comment\""));
        assertEquals(List.of("0xFFL", "1e-3", "1.5"), tokenizer.tokenize("0xFFL 1e-3 1.5"));
        assertEquals(List.of("\"\"\"line // keep\"\"\""),
                tokenizer.tokenize("\"\"\"line // keep\"\"\""));
        assertEquals(List.of("'a'", "'\\''"), tokenizer.tokenize("'a' '\\''"));
        assertEquals(List.of(), tokenizer.tokenize("   \n\t "));
        assertEquals(List.of(), tokenizer.tokenize(null));
    }

    @Test
    void renamedIdentifiersProduceIdenticalTokens() throws Exception {
        Path root = Files.createDirectories(tempDir.resolve("submissions"));
        writeSubmission(root, "TeamA", "Solution.java",
                "public class Alpha { int sum(int a, int b) { return a + b; } }");
        writeSubmission(root, "TeamB", "Solution.java",
                "// copied with renamed variables\n"
                        + "public class Beta { int total(int first, int second) { "
                        + "return first + second; } }");

        SubmissionPreparer preparer = new SubmissionPreparer(
                new SourceNormalizer(), new IdentifierReplacer(), new Tokenizer());
        List<Submission> submissions = new SubmissionLoader().load(root);
        assertEquals(2, submissions.size());

        PreparedSubmission first = preparer.prepare(submissions.get(0));
        PreparedSubmission second = preparer.prepare(submissions.get(1));
        assertEquals("TeamA", first.name());
        assertEquals(first.tokens(), second.tokens());
        assertEquals(List.of("public", "class", "ID", "{", "int", "ID", "(", "int", "ID", ",",
                "int", "ID", ")", "{", "return", "ID", "+", "ID", ";", "}", "}"), first.tokens());
    }

    @Test
    void loaderCombinesNestedJavaFilesAndRejectsMissingDirectory() throws Exception {
        Path root = Files.createDirectories(tempDir.resolve("submissions"));
        Path nested = Files.createDirectories(root.resolve("TeamC").resolve("util"));
        Files.writeString(nested.resolve("Helper.java"), "class Helper { }");
        Files.writeString(root.resolve("TeamC").resolve("Main.java"), "class Main { }");

        List<Submission> submissions = new SubmissionLoader().load(root);
        Submission team = submissions.get(0);
        assertEquals("TeamC", team.name());
        assertEquals(2, team.javaFiles().size());
        assertTrue(team.rawSource().contains("class Helper"));
        assertTrue(team.rawSource().contains("class Main"));

        PreparedSubmission prepared = new SubmissionPreparer(
                new SourceNormalizer(), new IdentifierReplacer(), new Tokenizer()).prepare(team);
        assertFalse(prepared.tokens().isEmpty());

        assertThrows(SubmissionReadException.class,
                () -> new SubmissionLoader().load(root.resolve("missing")));
    }

    private void writeSubmission(Path root, String team, String file, String source)
            throws IOException {
        Path directory = Files.createDirectories(root.resolve(team));
        Files.writeString(directory.resolve(file), source);
    }
}
