package com.ganghyeon.reviewlab.hello.api;

import com.ganghyeon.reviewlab.hello.application.HelloService;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hellos")
public class HelloController {
    private final HelloService service;

    public HelloController(HelloService service) {
        this.service = service;
    }

    @GetMapping
    public List<HelloResponse> getAll() {
        return service.getAll().stream().map(HelloResponse::from).toList();
    }

    @GetMapping("/{id}")
    public HelloResponse get(@PathVariable long id) {
        return HelloResponse.from(service.get(id));
    }

    @PostMapping
    public ResponseEntity<HelloResponse> create(@RequestBody HelloRequest request) {
        HelloResponse response = HelloResponse.from(service.create(request.message()));
        return ResponseEntity.created(URI.create("/api/hellos/" + response.id())).body(response);
    }

    @PatchMapping("/{id}")
    public HelloResponse patch(@PathVariable long id, @RequestBody HelloRequest request) {
        return HelloResponse.from(service.patch(id, request.message()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
