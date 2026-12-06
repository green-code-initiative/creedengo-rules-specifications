package org.greencodeinitiative.mavenbuild.ruleexporter.domain;

import java.util.Optional;

public class RuleMetadata {

    private final RuleKey key;
    private final String language;
    private final String title;
    private final String terms;
    private final RuleSeverity severity;
    private final RuleStatus status;
    private final RuleInvalidation invalidation;

    private RuleMetadata(RuleKey key, String language, String title, String terms, RuleSeverity severity, RuleStatus status,
                         RuleInvalidation invalidation) {
        this.key = key;
        this.language = language;
        this.title = title;
        this.terms = terms;
        this.severity = severity;
        this.status = status;
        this.invalidation = invalidation;
    }

    public RuleKey getKey() {
        return this.key;
    }

    public String getLanguage() {
        return this.language;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTerms() {
        return this.terms;
    }

    public RuleSeverity getSeverity() {
        return this.severity;
    }

    public RuleStatus getStatus() {
        return this.status;
    }

    public Optional<RuleInvalidation> getInvalidation() {
        return Optional.ofNullable(this.invalidation);
    }

    @Override
    public String toString() {
        return (
            "RuleMetadata{" +
                    "key='" +
                    key +
                    '\'' +
                    ", language='" +
                    language +
                    '\'' +
                    ", title='" +
                    title +
                    '\'' +
                    ", terms='" +
                    terms +
                    '\'' +
                    ", severity=" +
                    severity +
                    ", status=" +
                    status +
                    '}'
        );
    }

    public static class Builder {

        private RuleKey key;
        private String language;
        private String title;
        private String terms;
        private RuleSeverity severity;
        private RuleStatus status;
        private RuleInvalidation invalidation;

        public Builder key(RuleKey key) {
            this.key = key;
            return this;
        }

        public Builder language(String language) {
            this.language = language;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder terms(String terms) {
            this.terms = terms;
            return this;
        }

        public Builder severity(RuleSeverity severity) {
            this.severity = severity;
            return this;
        }

        public Builder status(RuleStatus status) {
            this.status = status;
            return this;
        }

        public Builder invalidation(RuleInvalidation invalidation) {
            this.invalidation = invalidation;
            return this;
        }

        public RuleMetadata build() {
            return new RuleMetadata(key, language, title, terms, severity, status, invalidation);
        }
    }
}
