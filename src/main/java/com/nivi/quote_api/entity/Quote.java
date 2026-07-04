package com.nivi.quote_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "quotes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Quote {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)

    @Column(nullable = false, length = 1000)
    private Long id;

    @NotBlank(message = "Quote text is required")
    @Column(nullable = false, length = 1000)
    private String text;

    @NotBlank(message = "Author is required")
    @Column(nullable = false)
    private String author;

    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;
}
