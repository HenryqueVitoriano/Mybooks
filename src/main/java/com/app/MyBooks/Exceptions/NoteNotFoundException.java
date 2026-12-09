package com.app.MyBooks.Exceptions;

public class NoteNotFoundException extends RuntimeException{
    public NoteNotFoundException(){
        super("Não foi possivel encontrar essa nota");
    }
}
