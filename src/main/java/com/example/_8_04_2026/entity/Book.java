package com.example._8_04_2026.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 150)
    private String title;

    @NotBlank(message = "Tác giả không được để trống")
    @Size(min = 2, max = 100)
    private String author;

    @NotBlank(message = "ISBN không được để trống")
    @Pattern(regexp = "\\d{13}", message = "ISBN phải đúng 13 chữ số")
    @Column(unique = true)
    private String isbn;

    @NotNull(message = "Năm xuất bản không được để trống")
    @Min(value = 1900)
    @Max(value = 2026)
    private Integer publicationYear;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "1000")
    @DecimalMax(value = "1000000")
    private Double price;
}
