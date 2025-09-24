//Задачи на компаратор (Comparable)

//16. Создать класс Book1 с полями title, pages.
//Сортировать по количеству страниц.

import java.util.*;

public class Book1 implements Comparable<Book1> {
    private String tittle;
    private int pages;

    public Book1(String tittle, int pages){
        this.tittle = tittle;
        this.pages = pages;
    }

    @Override
    public int compareTo(Book1 other) {
        return Integer.compare(this.pages, other.pages);
    }

    @Override
    public String toString() {
        return tittle + " (" + pages + ")";
    }
}