//Задачи на компаратор (Comparable)

//19. Создать класс Student1 с полем averageGrade.
//Сортировать по баллу (по возрастанию).

import java.util.*;

public class Student1 implements Comparable<Student1> {
    private double averageGrade;

    public Student1(double averageGrade){
        this.averageGrade = averageGrade;
    }

    @Override
    public int compareTo(Student1 other) {
        return Double.compare(this.averageGrade, other.averageGrade);
    }

    @Override
    public String toString() {
        return String.valueOf(averageGrade);
    }
}