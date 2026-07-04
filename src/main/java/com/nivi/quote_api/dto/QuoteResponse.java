package com.nivi.quote_api.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Builder
public class QuoteResponse {

    private Long id;
    private  String text;
    private String author;
    private String category;
}
