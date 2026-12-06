package org.greencodeinitiative.mavenbuild.ruleexporter.infra;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleInvalidation;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleKey;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleMetadata;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleSeverity;
import org.greencodeinitiative.mavenbuild.ruleexporter.domain.RuleStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RuleMetadataWriterTest {

    @BeforeAll
    static void loadConfig() {
        ConfigLoader.load();
    }

    @Test
    void shouldWriteInvalidationOnlyForLanguagesHavingOne(@TempDir Path tempDir) throws Exception {
        Path output = tempDir.resolve("rules.json");

        new RuleMetadataWriter(output.toString()).writeRules(List.of(
                rule("java", new RuleInvalidation("not relevant", "https://example.org")),
                rule("php", null),
                rule("python", new RuleInvalidation("only description", null))
        ));

        JsonObject languages = read(output).getJsonArray("items").getJsonObject(0).getJsonObject("languages");
        JsonObject java = languages.getJsonObject("java").getJsonObject("invalidation");
        assertThat(java.getString("description")).isEqualTo("not relevant");
        assertThat(java.getString("reference")).isEqualTo("https://example.org");
        assertThat(languages.getJsonObject("php")).doesNotContainKey("invalidation");
        JsonObject python = languages.getJsonObject("python").getJsonObject("invalidation");
        assertThat(python.getString("description")).isEqualTo("only description");
        assertThat(python).doesNotContainKey("reference");
    }

    private static RuleMetadata rule(String language, RuleInvalidation invalidation) {
        return new RuleMetadata.Builder()
                .key(new RuleKey("GCI10"))
                .language(language)
                .title("title")
                .terms("terms")
                .severity(RuleSeverity.MINOR)
                .status(RuleStatus.READY)
                .invalidation(invalidation)
                .build();
    }

    private static JsonObject read(Path path) throws Exception {
        try (JsonReader reader = Json.createReader(Files.newBufferedReader(path))) {
            return reader.readObject();
        }
    }
}
