package com.victoriasegovia.splitthebill.domain.model;

import java.util.List;
import java.util.Objects;

public record PageResult<T>(
        List<T> items,
        int page,
        int size,
        long totalElements) {

    private static final String ITEMS_NOT_NULL = "Items cannot be null";

    public PageResult {
        items = List.copyOf(Objects.requireNonNull(items, ITEMS_NOT_NULL));
    }

    public int totalPages() {
        return (int) Math.ceil((double) totalElements / size);
    }
}
