package edu.os2.plagiarismchecker.preparation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Ameer — remove @Disabled when IdentifierReplacer is implemented. */
@Disabled("TODO(Ameer): implement tests after IdentifierReplacer.replaceIdentifiers()")
class IdentifierReplacerTest {

    @Test
    void replacesOnlyNonKeywordIdentifiers() {
        // TODO(Ameer): "public class Foo { int bar; }" -> keywords kept, Foo/bar -> ID.
        throw new UnsupportedOperationException("TODO(Ameer): implement test");
    }

    @Test
    void differentNamesYieldSameReplacedSource() {
        // TODO(Ameer): assert two renamed programs normalize to the same text.
        throw new UnsupportedOperationException("TODO(Ameer): implement test");
    }
}
