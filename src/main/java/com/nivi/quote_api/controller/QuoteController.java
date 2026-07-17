package com.nivi.quote_api.controller;

import com.nivi.quote_api.dto.QuoteResponse;
import com.nivi.quote_api.entity.Quote;
import com.nivi.quote_api.service.QuoteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "https://nivyasree-30.github.io")

@RestController
@RequestMapping("/api/quotes")
//@CrossOrigin(origins = "*")
@Valid
public class QuoteController {
    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping
    public QuoteResponse addQuoteResponse(@Valid @RequestBody Quote quote) {
        return quoteService.saveQuote(quote);
    }

    @GetMapping
    public List<QuoteResponse> getAllQuotes() {
        return quoteService.getAllQuotes();
    }
    @GetMapping("/{id}")
    public QuoteResponse getQuoteById(@PathVariable Long id) {
        return quoteService.getQuoteById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteQuote(@PathVariable Long id) {
        quoteService.deleteQuote(id);
        return "Quote deleted successfully!";
    }
    @GetMapping("/random")
    public QuoteResponse getRandomQuote() {
        return quoteService.getRandomQuote();
    }
    @GetMapping("/category/{category}")
    public List<QuoteResponse> getQuotesByCategory(@PathVariable String category) {
        return quoteService.getQuotesByCategory(category);
    }
    @PutMapping("/{id}")
    public QuoteResponse updateQuote(
            @PathVariable Long id,
            @Valid @RequestBody Quote quote) {

        return quoteService.updateQuote(id, quote);
    }




}
