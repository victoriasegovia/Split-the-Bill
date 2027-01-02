package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.PageResult;

class PageResultTest {

    private static final String ITEM = "item";
    private static final int PAGE = 0;
    private static final int SIZE = 20;
    private static final long TOTAL_ELEMENTS = 41;
    private static final int TOTAL_PAGES = 3;
    private static final PageResult<String> PAGE_RESULT = new PageResult<>(List.of(ITEM), PAGE, SIZE, TOTAL_ELEMENTS);

    @Test
    void totalPages_ShouldSucceed_ReturnRoundedUpPages() {

        assertEquals(TOTAL_PAGES, PAGE_RESULT.totalPages());
    }
}
