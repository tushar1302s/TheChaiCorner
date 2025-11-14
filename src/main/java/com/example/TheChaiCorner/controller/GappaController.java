package com.example.TheChaiCorner.controller;

import com.example.TheChaiCorner.Dto.GappaDto;
import com.example.TheChaiCorner.Service.GappaService;
import com.example.TheChaiCorner.model.Gappa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/quotes")
public class GappaController {
    @Autowired
    private GappaService gappaService;

    @PostMapping
    public Gappa create(@RequestBody GappaDto dto) {
        Gappa quote = new Gappa();
        quote.setText(dto.getText());
        quote.setAuthor(dto.getAuthor());
        quote.setCategory(dto.getCategory());
        return gappaService.addGappa(quote);
    }

    @GetMapping
    public List<Gappa> getAll() {
        return gappaService.getAll();
    }

    @GetMapping("/category/{category}")
    public List<Gappa> getByCategory(@PathVariable String category) {
        return gappaService.getByCategory(category);
    }

    @GetMapping("/random")
    public Optional<Gappa> getRandomQuote() {
        return gappaService.getRandomGappa();
    }
}
