//Задачи на коллекции и копирующие конструкторы

//1. Класс Book

//Создай класс Book с полями title и author.
//Реализуй:
//обычный конструктор с параметрами,
//копирующий конструктор.
//Создай список ArrayList<Book> и добавь туда несколько книг.

public class Book {
    public String tittle;
    public String author;

    Book(String tittle, String author){
        this.tittle = tittle;
        this.author = author;
    }

    Book(Book copy_of_book){
        this.tittle = copy_of_book.tittle;
        this.author = copy_of_book.author;
    }

    @Override
    public String toString(){
        return tittle + author;
    }
}
