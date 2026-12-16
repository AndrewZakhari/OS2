package edu.os2.plagiarismchecker.comparison;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.util.Constants;

public final class NgramGenerator {

    public Set<Ngram> generate(PreparedSubmission submission) {
        Objects.requireNonNull(submission, "submission");
        List<String> tokens = submission.tokens();
        if (tokens == null || tokens.size() < Constants.NGRAM_SIZE) {
            return Set.of();
        }
        Set<Ngram> ngrams = new HashSet<>();
        for (int startIndex = 0; startIndex + Constants.NGRAM_SIZE <= tokens.size(); startIndex++) {
            ngrams.add(Ngram.of(tokens, startIndex));
        }
        return Set.copyOf(ngrams);
    }
}
