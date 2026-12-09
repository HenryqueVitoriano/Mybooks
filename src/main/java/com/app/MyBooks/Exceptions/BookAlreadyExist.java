package com.app.MyBooks.Exceptions;

public class BookAlreadyExist extends RuntimeException {
    public BookAlreadyExist() {
        super("Livro já cadastrado na sua lista!");
    }
}
