//Задачи на компаратор (Comparable)

//18. Создать класс Car2 с полями brand, year.
//Сортировать по году выпуска.

import java.util.*;

public class Car2 implements Comparable<Car2> {
    private String brand;
    private int year;

    public Car2(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    @Override
    public int compareTo(Car2 other) {
        return Integer.compare(this.year, other.year);
    }

    @Override
    public String toString() {
        return brand + " (" + year + ")";
    }
}