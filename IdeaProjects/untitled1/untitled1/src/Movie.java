//Задачи на компаратор (Comparator)

//21. Создать класс Movie с полями title, rating, year.
//Сортировать по рейтингу (убывание).

public class Movie {
    public String title;
    public double rating;
    public int year;

    public Movie(String title, double rating, int year){
        this.title = title;
        this.rating = rating;
        this.year = year;
    }

    public String toString(){
        return title + " " + rating + " " + year;
    }
}