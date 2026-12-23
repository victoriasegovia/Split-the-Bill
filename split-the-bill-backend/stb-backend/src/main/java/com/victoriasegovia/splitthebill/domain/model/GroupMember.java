package com.victoriasegovia.splitthebill.domain.model;

import java.util.Objects;

public record GroupMember(
        Long memberId,
        String name) {

    private static final String NAME_NOT_NULL = "Member name cannot be null";
    private static final String NAME_NOT_BLANK = "Member name cannot be blank";

    public GroupMember {

        Objects.requireNonNull(name, NAME_NOT_NULL);

        if (name.isBlank()) {
            throw new IllegalArgumentException(NAME_NOT_BLANK);
        }
        
        name = name.trim();
    }

    public boolean hasName(String otherName) {
        return otherName != null && name.equalsIgnoreCase(otherName.trim());
    }
}
