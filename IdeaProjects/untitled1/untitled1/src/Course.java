//5. Класс Course

//Создай класс Course с полями tittle, students (ArrayList<String>).
//Сделай два конструктора:
//конструктор с параметрами,
//копирующий конструктор.
//Добавь несколько курсов в список ArrayList<Course>.

import java.util.*;

public class Course {
    public String tittle;
    public ArrayList<String> students;

    public Course(String tittle, ArrayList<String> students){
        this.tittle = tittle;
        this.students = new ArrayList<>(students);
    }

   public Course(Course copy_of_course){
        this.tittle = copy_of_course.tittle;
        this.students = new ArrayList<>(copy_of_course.students);
    }

    public void addStudents(String student){
        this.students.add(student);
    }

    @Override
    public String toString(){
        return tittle + " " + students;
    }
}