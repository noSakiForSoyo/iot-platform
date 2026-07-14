package com.nosakiforsoyo.iotplatform.model.result;

import java.util.List;

public class PageResult<T>  {

    private List<T> content;
    private Long totalElements;
    private Long totalPages;
    private Long currentPage;
    private Long pageSize;

    public static <T> PageResult<T> of(List<T> content, Long totalElements, Long totalPages, Long currentPage, Long pageSize) {
        PageResult<T> pageResult = new PageResult<T>();
        pageResult.content = content;
        pageResult.totalElements = totalElements;
        pageResult.totalPages = totalPages;
        pageResult.currentPage = currentPage;
        pageResult.pageSize = pageSize;
    }
}
