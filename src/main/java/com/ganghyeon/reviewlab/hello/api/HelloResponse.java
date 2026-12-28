package com.ganghyeon.reviewlab.hello.api;

import com.ganghyeon.reviewlab.hello.domain.HelloMessage;

public record HelloResponse(long id, String message) {
    public static HelloResponse from(HelloMessage hello) {
        return new HelloResponse(hello.id(), hello.message());
    }
}
