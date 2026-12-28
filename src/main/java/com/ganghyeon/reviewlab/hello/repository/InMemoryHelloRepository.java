package com.ganghyeon.reviewlab.hello.repository;

import com.ganghyeon.reviewlab.hello.domain.HelloMessage;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryHelloRepository implements HelloRepository {
    private final ConcurrentHashMap<Long, HelloMessage> messages = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public HelloMessage save(HelloMessage hello) {
        messages.put(hello.id(), hello);
        return hello;
    }

    @Override
    public Optional<HelloMessage> findById(long id) {
        return Optional.ofNullable(messages.get(id));
    }

    @Override
    public List<HelloMessage> findAll() {
        return messages.values().stream()
                .sorted(Comparator.comparingLong(HelloMessage::id))
                .toList();
    }

    @Override
    public boolean deleteById(long id) {
        return messages.remove(id) != null;
    }
}
