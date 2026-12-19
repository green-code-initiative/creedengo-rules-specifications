package org.greencodeinitiative.mavenbuild.ruleexporter.infra;

import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleDescriptionFile;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RuleFactoryTest {

    public static final String GCI_123 = "GCI123";
    private RuleFactory ruleFactory;

    @BeforeEach
    void setUp() {
        ruleFactory = new RuleFactory();
    }

    @Test
    @DisplayName("Should create Rule when HTML description file exists")
    void shouldCreateRuleWhenHtmlDescriptionFileExists(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve(GCI_123));
        Path languageDir = Files.createDirectories(ruleDir.resolve("java"));
        Path htmlPath = Files.createFile(languageDir.resolve(GCI_123 + ".html"));
        Files.createFile(ruleDir.resolve("GCI123.json"));

        // When
        Optional<RuleDescriptionFile> result = ruleFactory.createFromHtmlDescription(htmlPath);

        // Then
        assertThat(result).isPresent();
        RuleDescriptionFile rule = result.get();
        assertThat(rule.getRuleKey().toString()).hasToString(GCI_123);
        assertThat(rule.getLanguage()).hasToString("java");
    }

    @Test
    @DisplayName("Should return empty when HTML file does not exist")
    void shouldReturnEmptyWhenHtmlFileDoesNotExist(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve(GCI_123));
        Path languageDir = Files.createDirectories(ruleDir.resolve("java"));
        Path htmlPath = languageDir.resolve(GCI_123 + ".html"); // Not created
        Files.createFile(ruleDir.resolve(GCI_123 + ".json"));

        // When
        Optional<RuleDescriptionFile> result = ruleFactory.createFromHtmlDescription(htmlPath);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should return empty when metadata file does not exist")
    void shouldReturnEmptyWhenMetadataFileDoesNotExist(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve(GCI_123));
        Path languageDir = Files.createDirectories(ruleDir.resolve("java"));
        Path htmlPath = Files.createFile(languageDir.resolve(GCI_123 + ".html"));
        // Metadata file not created

        // When
        Optional<RuleDescriptionFile> result = ruleFactory.createFromHtmlDescription(htmlPath);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should return empty when path does not match pattern")
    void shouldReturnEmptyWhenPathDoesNotMatchPattern(@TempDir Path tempDir) throws Exception {
        // Given
        Path invalidPath = Files.createFile(tempDir.resolve("invalid.html"));

        // When
        Optional<RuleDescriptionFile> result = ruleFactory.createFromHtmlDescription(invalidPath);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("Should return correct metadata path")
    void shouldReturnCorrectMetadataPath(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve(GCI_123));
        Path languageDir = Files.createDirectories(ruleDir.resolve("java"));
        Path htmlPath = languageDir.resolve(GCI_123 + ".html");
        RuleDescriptionFile rule = new RuleDescriptionFile(htmlPath.toString(), GCI_123, "java");

        // When
        Path metadataPath = rule.getMetadataPath();

        // Then
        assertThat(metadataPath).isEqualTo(ruleDir.resolve(GCI_123 + ".json"));
    }

    @Test
    @DisplayName("Should return correct specific metadata path")
    void shouldReturnCorrectSpecificMetadataPath(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve(GCI_123));
        Path languageDir = Files.createDirectories(ruleDir.resolve("java"));
        Path htmlPath = languageDir.resolve(GCI_123 + ".html");
        RuleDescriptionFile rule = new RuleDescriptionFile(htmlPath.toString(), GCI_123, "java");

        // When
        Path specificMetadataPath = rule.getSpecificMetadataPath();

        // Then
        assertThat(specificMetadataPath).isEqualTo(languageDir.resolve(GCI_123 + ".json"));
    }

    @Test
    @DisplayName("Should return correct HTML description target path")
    void shouldReturnCorrectHtmlDescriptionTargetPath() {
        // Given
        Path targetDir = Path.of("target/classes");
        RuleDescriptionFile rule = new RuleDescriptionFile("some/path/" + GCI_123 + "/java/" + GCI_123 + ".html", GCI_123, "java");

        // When
        Path targetPath = rule.getHtmlDescriptionTargetPath(targetDir);

        // Then
        assertThat(targetPath).isEqualTo(Path.of("target/classes/java/" + GCI_123 + ".html"));
    }

    @Test
    @DisplayName("Should return correct metadata target path")
    void shouldReturnCorrectMetadataTargetPath() {
        // Given
        Path targetDir = Path.of("target/classes");
        RuleDescriptionFile rule = new RuleDescriptionFile("some/path/" + GCI_123 + "/java/" + GCI_123 + ".html", GCI_123, "java");

        // When
        Path targetPath = rule.getMetadataTargetPath(targetDir);

        // Then
        assertThat(targetPath).isEqualTo(Path.of("target/classes/java/" + GCI_123 + ".json"));
    }

    @Test
    @DisplayName("Should compute terms of the rule correctly")
    void shouldComputeTermsOfTheRuleCorrectly() {
        // Given
        String resourcePath = "maven-build/test/resources/rules-html/GCI36";
        RuleDescriptionFile rule = new RuleDescriptionFile(resourcePath + "/javascript/GCI36.html", "GCI36", "");

        // When
        String terms = ruleFactory.toRuleMetadata(rule, Path.of(resourcePath)).getTerms();

        // Then
        assertThat(terms).isEqualTo("actively appropriate areas articles audio audiofile autoplay autoplaying avoid battery browsers commence compliant conception configuring connectivity consume consumes consumption content contributing controls costs crucial designersethiques devices documentation download drain ecodesign ecoindex energy engaging environmental especially files guidelines however impact increased internet issue leading leads limited media might mitigate mobile noncompliant particularly plans playback posts potentially practices preload preloading prevent resources return segments settings sound still unnecessary usage users video videos without");
    }

    @Test
    @DisplayName("Should handle different languages")
    void shouldHandleDifferentLanguages(@TempDir Path tempDir) throws Exception {
        // Given
        Path ruleDir = Files.createDirectories(tempDir.resolve("GCI456"));
        Path languageDir = Files.createDirectories(ruleDir.resolve("javascript"));
        Path htmlPath = Files.createFile(languageDir.resolve("GCI456.html"));
        Files.createFile(ruleDir.resolve("GCI456.json"));

        // When
        Optional<RuleDescriptionFile> result = ruleFactory.createFromHtmlDescription(htmlPath);

        // Then
        assertThat(result).isPresent();
        RuleDescriptionFile rule = result.get();
        assertThat(rule.getRuleKey().toString()).hasToString("GCI456");
        assertThat(rule.getLanguage()).isEqualTo("javascript");
    }

    @Test
    @DisplayName("Should read invalidation from metadata file")
    void shouldReadInvalidationFromMetadata(@TempDir Path tempDir) throws Exception {
        // Given
        RuleDescriptionFile rule = writeRule(tempDir, """
                {"title": "t", "status": "deprecated", "defaultSeverity": "Minor",
                 "invalidation": {"description": "not relevant", "reference": "https://example.org"}}
                """);

        // When
        RuleMetadata metadata = ruleFactory.toRuleMetadata(rule, tempDir);

        // Then
        assertThat(metadata.getInvalidation()).isPresent();
        assertThat(metadata.getInvalidation().get().getDescription()).contains("not relevant");
        assertThat(metadata.getInvalidation().get().getReference()).contains("https://example.org");
    }

    @Test
    @DisplayName("Should have no invalidation when absent from metadata file")
    void shouldHaveNoInvalidationWhenAbsent(@TempDir Path tempDir) throws Exception {
        // Given
        RuleDescriptionFile rule = writeRule(tempDir, """
                {"title": "t", "status": "ready", "defaultSeverity": "Minor"}
                """);

        // When
        RuleMetadata metadata = ruleFactory.toRuleMetadata(rule, tempDir);

        // Then
        assertThat(metadata.getInvalidation()).isEmpty();
    }

    @Test
    @DisplayName("Should refuse invalidation on a non-deprecated rule")
    void shouldRefuseInvalidationOnNonDeprecatedRule(@TempDir Path tempDir) throws Exception {
        // Given
        RuleDescriptionFile rule = writeRule(tempDir, """
                {"title": "t", "status": "ready", "defaultSeverity": "Minor",
                 "invalidation": {"description": "not relevant"}}
                """);

        // When / Then
        assertThatThrownBy(() -> ruleFactory.toRuleMetadata(rule, tempDir))
                .isInstanceOf(ProcessException.class)
                .hasMessageContaining("only allowed for deprecated rules")
                .hasMessageContaining(GCI_123);
    }

    private static RuleDescriptionFile writeRule(Path targetDir, String json) throws Exception {
        Path languageDir = Files.createDirectories(targetDir.resolve("java"));
        Files.writeString(languageDir.resolve(GCI_123 + ".json"), json);
        Path html = languageDir.resolve(GCI_123 + ".html");
        Files.writeString(html, "<p>content</p>");
        return new RuleDescriptionFile(html.toString(), GCI_123, "java");
    }
}
