//Задачи на компаратор (Comparator)

//21. Создать класс Movie с полями title, rating, year.
//Сортировать по рейтингу (убывание).

import java.util.*;

public class MovieComparator implements Comparator<Movie> {

    @Override
    public int compare(Movie movie1, Movie movie2) {

        return Double.compare(movie2.rating, movie1.rating);
    }
}