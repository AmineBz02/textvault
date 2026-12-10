package com.textvault.controller;

import com.textvault.dto.CreateTextRequest;
import com.textvault.dto.TextResponse;
import com.textvault.service.TextService;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;



import java.util.List;

@RestController
@RequestMapping("/api/texts")
public class TextController {

    private final TextService textService;

    public TextController(TextService textService) {
        this.textService = textService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TextResponse create(
            @Valid @RequestBody CreateTextRequest request) {
        return textService.create(request);
    }

    @GetMapping
    public List<TextResponse> findAll() {
        return textService.findAll();
    }
    @GetMapping("/{id}")
    public TextResponse findById(@PathVariable Long id) {
        return textService.findById(id);
}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        textService.delete(id);
}
}