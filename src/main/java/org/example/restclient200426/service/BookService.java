package org.example.restclient200426.service;

import org.example.restclient200426.model.Book;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Service
public class BookService {

    private final RestClient restClient;

    public BookService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://my-json-server.typicode.com/Flooooooooooorian/BookApi/books")
                //.defaultHeader("Authorization", "Bearer " + key) <- NUR wenn Key notwendig!
                .build();
    }

//"https://my-json-server.typicode.com/Flooooooooooorian/BookApi/books/1"
    public List<Book> getAllBooks() {
        return Arrays.stream(restClient.get()
                .retrieve() //Schickt Anfrage ab!
                .body(Book[].class))
                .toList();

    }

    public Book getById(String id) {
        return restClient.get()
                .uri("/"+id)
                .retrieve()
                .body(Book.class);
    }

    public Book post(Book newBook) {
        return restClient.post()
                .contentType(MediaType.APPLICATION_JSON)
                .body(newBook)
                .retrieve()
                .body(Book.class);
    }
}
