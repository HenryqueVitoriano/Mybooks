package com.app.MyBooks.Exceptions;

public class BookNotFoundException extends RuntimeException{

    public BookNotFoundException(){
        super("Não foi possivel encontrar esse livro! Verifique se o ISBN está correto");
    }
}
