package com.example._8_04_2026.controller;

import com.example._8_04_2026.entity.Book;
import com.example._8_04_2026.repository.BookRepository;
import com.example._8_04_2026.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final BookRepository bookRepository;

    @GetMapping
    public String listBooks(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "title") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model
    ) {

        var bookPage = bookService.getAll(keyword, page, sortField, sortDir);

        model.addAttribute("bookPage", bookPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);

        return "book-list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @PostMapping("/save")
    public String saveBook(
            @Valid @ModelAttribute("book") Book book,
            BindingResult result
    ) {

        if (book.getId() == null && bookRepository.existsByIsbn(book.getIsbn())) {
            result.rejectValue("isbn", "error.book", "ISBN đã tồn tại");
        }

        if (book.getId() != null &&
                bookRepository.existsByIsbnAndIdNot(book.getIsbn(), book.getId())) {
            result.rejectValue("isbn", "error.book", "ISBN đã tồn tại");
        }

        if (result.hasErrors()) {
            return "book-form";
        }

        bookService.save(book);

        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model
    ) {
        model.addAttribute("book", bookService.findById(id));
        return "book-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
