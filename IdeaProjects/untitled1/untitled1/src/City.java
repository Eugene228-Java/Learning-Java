//Задачи на компаратор (Comparable)

//20. Создать класс City с полем population.
//Сортировать по населению.

import java.util.*;

public class City implements Comparable<City> {
    private int population;

    public City(int population){
        this.population = population;
    }

    @Override
    public int compareTo(City other) {
        return Double.compare(other.population, this.population);
    }

    @Override
    public String toString() {
        return String.valueOf(population);
    }
}