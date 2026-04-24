package com.yibao.util;

import com.yibao.entity.PageResult;
import org.springframework.data.domain.Page;
import java.util.List;

public class PageUtil {

    private PageUtil() {}

    public static <T> PageResult<T> convertToPageResult(Page<T> page) {
        return new PageResult<>(
            page.getContent(),
            page.getNumber() + 1,
            page.getSize(),
            page.getTotalElements()
        );
    }

    public static <T> PageResult<T> createEmptyPageResult(int page, int pageSize) {
        return new PageResult<>(List.of(), page, pageSize, 0);
    }

    public static int validatePageNumber(int page) {
        return Math.max(1, page);
    }

    public static int validatePageSize(int pageSize, int maxAllowed, int defaultSize) {
        if (pageSize <= 0) return defaultSize;
        return Math.min(pageSize, maxAllowed);
    }
}
