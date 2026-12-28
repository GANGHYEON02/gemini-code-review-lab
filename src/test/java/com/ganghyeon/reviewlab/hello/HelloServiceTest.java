package com.ganghyeon.reviewlab.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ganghyeon.reviewlab.hello.application.HelloService;
import com.ganghyeon.reviewlab.hello.domain.HelloMessage;
import com.ganghyeon.reviewlab.hello.repository.InMemoryHelloRepository;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class HelloServiceTest {
    private final HelloService service = new HelloService(new InMemoryHelloRepository());

    @Test
    void createGetPatchDelete() {
        HelloMessage created = service.create("Hello, World!");
        assertEquals("Hello, World!", service.get(created.id()).message());
        assertEquals("Hello, Spring!", service.patch(created.id(), "Hello, Spring!").message());
        assertEquals(1, service.getAll().size());
        service.delete(created.id());
        assertThrows(NoSuchElementException.class, () -> service.get(created.id()));
    }

    @Test
    void blankMessageIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.create(" "));
    }
}
