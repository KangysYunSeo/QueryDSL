package com.example.sisa_querydsl.repository;

import com.example.sisa_querydsl.model.Product;

import java.util.List;

public interface ProductQueryDslRepository {
    enum SearchType {
        TITLE,
        DESCRIPTION,
        BOTH
    }

    List<Product> queryByKeyword(String keyword, SearchType searchType, long offset, long limit);
}
