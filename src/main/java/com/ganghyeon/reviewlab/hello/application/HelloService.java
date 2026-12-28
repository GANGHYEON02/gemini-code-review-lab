package com.ganghyeon.reviewlab.hello.application;

import com.ganghyeon.reviewlab.hello.domain.HelloMessage;
import com.ganghyeon.reviewlab.hello.repository.HelloRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;

@Service
public class HelloService {
    private final HelloRepository repository;

    public HelloService(HelloRepository repository) {
        this.repository = repository;
    }

    public HelloMessage create(String message) {
        String validMessage = requireMessage(message);
        return repository.save(new HelloMessage(repository.nextId(), validMessage));
    }

    public HelloMessage get(long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("인사를 찾을 수 없습니다: " + id));
    }

    public List<HelloMessage> getAll() {
        return repository.findAll();
    }

    public HelloMessage patch(long id, String message) {
        HelloMessage current = get(id);
        if (message == null) {
            return current;
        }
        return repository.save(current.withMessage(requireMessage(message)));
    }

    public void delete(long id) {
        if (!repository.deleteById(id)) {
            throw new NoSuchElementException("인사를 찾을 수 없습니다: " + id);
        }
    }

    private String requireMessage(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("message는 비어 있을 수 없습니다.");
        }
        return message.trim();
    }
}
