package com.ganghyeon.reviewlab.hello.repository;

import com.ganghyeon.reviewlab.hello.domain.HelloMessage;
import java.util.List;
import java.util.Optional;

public interface HelloRepository {
    long nextId();

    HelloMessage save(HelloMessage hello);

    Optional<HelloMessage> findById(long id);

    List<HelloMessage> findAll();

    boolean deleteById(long id);
}
