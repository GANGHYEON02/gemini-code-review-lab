package com.ganghyeon.reviewlab.hello.domain;

public record HelloMessage(long id, String message) {
    public HelloMessage withMessage(String newMessage) {
        return new HelloMessage(id, newMessage);
    }
}
