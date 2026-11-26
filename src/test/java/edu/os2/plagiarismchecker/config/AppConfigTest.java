package edu.os2.plagiarismchecker.config;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Andrew — remove @Disabled when AppConfig.load() is implemented. */
@Disabled("TODO(Andrew): implement tests after AppConfig.load()")
class AppConfigTest {

    @Test
    void loadsValidConfiguration() {
        // TODO(Andrew): assert directory/threshold/threadCount from a temp properties file.
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }

    @Test
    void rejectsOutOfRangeThresholdAndThreadCount() {
        // TODO(Andrew): assert InvalidConfigurationException for -1, 101 and negative counts.
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }
}
