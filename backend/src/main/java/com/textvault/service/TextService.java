package com.textvault.service;

import com.textvault.dto.CreateTextRequest;
import com.textvault.dto.TextResponse;
import com.textvault.exception.TextNotFoundException;
import com.textvault.model.Text;
import com.textvault.repository.TextRepository;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;


@Service
public class TextService {

    private final TextRepository repository;

    public TextService(TextRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public TextResponse create(CreateTextRequest request) {
        Text text = repository.save(
            new Text(request.content())
        );

        return toResponse(text);
    }
    @Transactional
    public List<TextResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public TextResponse findById(Long id) {
        Text text = repository.findById(id)
                .orElseThrow(() -> new TextNotFoundException(id));

        return toResponse(text);
    }
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new TextNotFoundException(id);
        }

        repository.deleteById(id);
}
    private TextResponse toResponse(Text text) {
        return new TextResponse(
            text.getId(),
            text.getContent(),
            text.getCreatedAt()
        );
    }
    
}
