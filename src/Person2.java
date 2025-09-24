//Задачи на компаратор (Comparable)

//17. Создать класс Person2 с полями name, age.
//Сортировать по имени в алфавитном порядке.

import java.util.*;

public class Person2 implements Comparable<Person2> {
    private String name;
    private int age;

    public Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Person2 other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
