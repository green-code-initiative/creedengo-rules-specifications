package org.greencodeinitiative.mavenbuild.ruleexporter.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RuleMetadataTest {

    private RuleMetadata ruleMetadata;

    @BeforeEach
    void setUp() {
        ruleMetadata = new RuleMetadata.Builder()
                .key(new RuleKey("GCI10"))
                .language("java")
                .title("title")
                .terms("very bad issue")
                .severity(RuleSeverity.INFO)
                .status(RuleStatus.READY)
                .build();
    }

    @Test
    void builder() {
        assertThat(ruleMetadata.getKey()).isEqualTo(new RuleKey("GCI10"));
        assertThat(ruleMetadata.getLanguage()).isEqualTo("java");
        assertThat(ruleMetadata.getTitle()).isEqualTo("title");
        assertThat(ruleMetadata.getTerms()).isEqualTo("very bad issue");
        assertThat(ruleMetadata.getSeverity()).isEqualTo(RuleSeverity.INFO);
        assertThat(ruleMetadata.getStatus()).isEqualTo(RuleStatus.READY);
    }

    @Test
    void asString() {
        assertThat(ruleMetadata.toString()).isEqualTo(
            "RuleMetadata{key='GCI10', language='java', title='title', terms='very bad issue', severity=INFO, status=READY}"
        );
    }

    @Test
    void invalidationIsEmptyByDefault() {
        assertThat(ruleMetadata.getInvalidation()).isEmpty();
    }

    @Test
    void builderWithInvalidation() {
        RuleMetadata rule = new RuleMetadata.Builder()
                .key(new RuleKey("GCI10"))
                .invalidation(new RuleInvalidation("not relevant", "https://example.org"))
                .build();

        assertThat(rule.getInvalidation()).isPresent();
        assertThat(rule.getInvalidation().get().getDescription()).contains("not relevant");
        assertThat(rule.getInvalidation().get().getReference()).contains("https://example.org");
    }

    @Test
    void invalidationFieldsAreOptional() {
        RuleInvalidation invalidation = new RuleInvalidation(null, null);

        assertThat(invalidation.getDescription()).isEmpty();
        assertThat(invalidation.getReference()).isEmpty();
    }
}
