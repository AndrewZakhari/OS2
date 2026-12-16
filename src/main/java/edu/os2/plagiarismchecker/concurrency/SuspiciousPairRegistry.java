package edu.os2.plagiarismchecker.concurrency;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

import edu.os2.plagiarismchecker.model.SimilarityResult;

public final class SuspiciousPairRegistry {

    private final List<SimilarityResult> results = new CopyOnWriteArrayList<>();

    public void recordIfSuspicious(SimilarityResult result) {
        Objects.requireNonNull(result, "result");
        if (result.suspicious()) {
            results.add(result);
        }
    }

    public List<SimilarityResult> snapshotSortedBySimilarity() {
        List<SimilarityResult> sorted = new ArrayList<>(results);
        sorted.sort(Comparator.comparingDouble(SimilarityResult::similarityPercent).reversed());
        return List.copyOf(sorted);
    }
}
