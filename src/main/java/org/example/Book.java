package org.example;
public class Book{
    private String _title;
    private int _publicationYear;
    private float _price;
    private String _author;

    public Book(String _title, int _publicationYear, float _price, String _author) {
        this._title = _title;
        this._publicationYear = _publicationYear;
        this._price = _price;
        this._author = _author;
    }

    public String get_title() {
        return _title;
    }

    public int get_publicationYear() {
        return _publicationYear;
    }

    public float get_price() {
        return _price;
    }

    public String get_author() {
        return _author;
    }
}

