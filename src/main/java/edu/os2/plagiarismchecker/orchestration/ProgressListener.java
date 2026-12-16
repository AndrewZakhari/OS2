package edu.os2.plagiarismchecker.orchestration;

import edu.os2.plagiarismchecker.model.CheckReport;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.WorkerStatus;

public interface ProgressListener {

    void onSubmissionDiscovered(String name, int index);

    void onSubmissionPrepared(String name, int preparedCount, int total);

    void onPreparationFinished(int total);

    void onPairCompared(SimilarityResult result, int comparedCount, int totalPairs);

    void onWorkerStatusChanged(WorkerStatus status);

    void onFinished(CheckReport report);

    void onError(String phase, Throwable cause);
}
