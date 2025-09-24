//Задачи на коллекции и копирующие конструкторы

//2. Класс Student

//Создай класс Student с полями name, age, grades (список оценок, ArrayList<Integer>).
//Реализуй конструктор с параметрами и копирующий конструктор.
//Создай список студентов и скопируй одного из них.

import java.util.*;

public class Student {
    public String name;
    public int age;
    ArrayList<Integer> grades;

    Student(String name, int age, ArrayList<Integer> grades){
        this.name = name;
        this.age = age;
        this.grades = new ArrayList<>(grades);
    }

    Student(Student copy_of_student){
        this.name = copy_of_student.name;
        this.age = copy_of_student.age;
        this.grades = new ArrayList<>(copy_of_student.grades);
    }

    @Override
    public String toString(){
        return name + " " + age + " " + grades;
    }
}
