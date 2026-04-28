package com.example._8_04_2026.service;

import com.example._8_04_2026.entity.Book;
import org.springframework.data.domain.Page;

public interface BookService {

    Page<Book> getAll(String keyword, int page, String sortField, String sortDir);

    void save(Book book);

    Book findById(Long id);

    void delete(Long id);
}
