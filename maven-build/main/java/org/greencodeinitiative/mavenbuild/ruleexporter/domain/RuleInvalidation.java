package org.greencodeinitiative.mavenbuild.ruleexporter.domain;

import java.util.Optional;

public class RuleInvalidation {

    private final String description;
    private final String reference;

    public RuleInvalidation(String description, String reference) {
        this.description = description;
        this.reference = reference;
    }

    public Optional<String> getDescription() {
        return Optional.ofNullable(description);
    }

    public Optional<String> getReference() {
        return Optional.ofNullable(reference);
    }
}
