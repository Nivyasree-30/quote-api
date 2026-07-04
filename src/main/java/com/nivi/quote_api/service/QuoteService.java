

package com.nivi.quote_api.service;

import com.nivi.quote_api.dto.QuoteResponse;
import com.nivi.quote_api.entity.Quote;
import com.nivi.quote_api.exception.QuoteNotFoundException;
import com.nivi.quote_api.repository.QuoteRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuoteService {

    private final QuoteRepository quoteRepository;

    public QuoteService(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    // Convert Entity to DTO
    private QuoteResponse mapToResponse(Quote quote) {
        return QuoteResponse.builder()
                .id(quote.getId())
                .text(quote.getText())
                .author(quote.getAuthor())
                .category(quote.getCategory())
                .build();
    }

    // Save Quote
    public QuoteResponse saveQuote(Quote quote) {
        Quote savedQuote = quoteRepository.save(quote);
        return mapToResponse(savedQuote);
    }

    // Get All Quotes
    public List<QuoteResponse> getAllQuotes() {
        return quoteRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Quote By Id
    public QuoteResponse getQuoteById(Long id) {
        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() -> new QuoteNotFoundException("Quote not found with id: " + id));
        if (quote == null) {
            return null;
        }

        return mapToResponse(quote);
    }

    // Delete Quote
    public void deleteQuote(Long id) {
        quoteRepository.deleteById(id);
    }

    // Get Random Quote
    public QuoteResponse getRandomQuote() {
        Quote quote = quoteRepository.findRandomQuote();
        return mapToResponse(quote);
    }

    // Get Quotes By Category
    public List<QuoteResponse> getQuotesByCategory(String category) {
        return quoteRepository.findByCategory(category)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public QuoteResponse updateQuote(Long id, Quote updatedQuote) {

        Quote existingQuote = quoteRepository.findById(id)
                .orElseThrow(() -> new QuoteNotFoundException("Quote not found with id: " + id));

        existingQuote.setText(updatedQuote.getText());
        existingQuote.setAuthor(updatedQuote.getAuthor());
        existingQuote.setCategory(updatedQuote.getCategory());

        Quote savedQuote = quoteRepository.save(existingQuote);

        return mapToResponse(savedQuote);
    }
}

