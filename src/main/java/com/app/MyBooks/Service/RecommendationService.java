package com.app.MyBooks.Service;

import com.app.MyBooks.Model.Entities.Book;
import com.app.MyBooks.Model.Entities.BooksStatus;
import com.app.MyBooks.Repository.BooksRepository;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    private final BooksRepository repository;
    private final ChatClient chatClient;

    public RecommendationService(BooksRepository repository, ChatClient.Builder geminiChat){
        this.repository = repository;
        this.chatClient = geminiChat.build();
    }

    public String recommendations() {
        String books = repository.findAll().stream().
                filter(book -> book.getStatus() == BooksStatus.WISH).sorted(Comparator.comparing(Book::getNote).reversed()).
                map(book -> book.getTitle() + " wrote by: " + book.getAuthor() + " note: " + book.getNote()).collect(Collectors.joining("\n"));

        return chatClient.prompt("Me dê recomendações de livros similares a esses:" + books).call().content();
    }
}
