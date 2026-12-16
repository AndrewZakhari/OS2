package edu.os2.plagiarismchecker.config;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.Properties;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import edu.os2.plagiarismchecker.exception.InvalidConfigurationException;

class AppConfigTest {

    @TempDir
    Path tempDir;

    private Properties validProperties() {
        Properties properties = new Properties();
        properties.setProperty("submissions.directory", tempDir.toString());
        properties.setProperty("similarity.threshold", "70");
        properties.setProperty("threads.count", "2");
        properties.setProperty("gui.step-delay-millis", "5");
        return properties;
    }

    @Test
    void loadsValidConfiguration() throws InvalidConfigurationException {
        AppConfig config = AppConfig.parse(validProperties());
        assertEquals(tempDir, config.submissionDirectory());
        assertEquals(70.0, config.similarityThreshold());
        assertEquals(2, config.threadCount());
        assertEquals(5L, config.stepDelayMillis());
    }

    @Test
    void rejectsZeroAndNegativeThreadCounts() {
        Properties properties = validProperties();
        properties.setProperty("threads.count", "0");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("threads.count", "-1");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("threads.count", String.valueOf(AppConfig.defaultThreadCount()));
        assertDoesNotThrow(() -> AppConfig.parse(properties));
    }

    @Test
    void missingKeysUseDocumentedDefaults() throws InvalidConfigurationException {
        Properties properties = new Properties();
        properties.setProperty("submissions.directory", tempDir.toString());
        AppConfig config = AppConfig.parse(properties);
        assertEquals(70.0, config.similarityThreshold());
        assertEquals(AppConfig.defaultThreadCount(), config.threadCount());
        assertEquals(0L, config.stepDelayMillis());
    }

    @Test
    void rejectsOutOfRangeValues() {
        Properties properties = validProperties();
        properties.setProperty("similarity.threshold", "-1");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("similarity.threshold", "101");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("similarity.threshold", "70");
        properties.setProperty("threads.count", String.valueOf(AppConfig.defaultThreadCount() + 1));
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));
    }

    @Test
    void rejectsBadDirectoryAndNonNumericValues() {
        Properties properties = validProperties();
        properties.setProperty("submissions.directory", tempDir.resolve("missing").toString());
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("submissions.directory", tempDir.toString());
        properties.setProperty("similarity.threshold", "many");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("similarity.threshold", "70");
        properties.setProperty("gui.step-delay-millis", "-5");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));
    }

    @Test
    void rejectsMalformedNumbersAndMissingDirectoryKey() {
        Properties properties = validProperties();
        properties.setProperty("threads.count", "many");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("threads.count", "2");
        properties.setProperty("gui.step-delay-millis", "later");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));

        properties.setProperty("gui.step-delay-millis", "0");
        properties.remove("submissions.directory");
        assertThrows(InvalidConfigurationException.class, () -> AppConfig.parse(properties));
    }

    @Test
    void loadFindsBundledResource() throws InvalidConfigurationException {
        AppConfig config = AppConfig.load();
        assertTrue(config.submissionDirectory().toString().contains("testdata"));
        assertEquals(70.0, config.similarityThreshold());
    }
}
