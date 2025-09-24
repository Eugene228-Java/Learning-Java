// Задачи на коллекции (Collections)

//19. Создай список студентов (Student), добавь их в ArrayList и отсортируй сначала по имени, потом по возрасту.

import java.util.*;

public class Student2Comparator implements Comparator<Student2> {
    public int compare(Student2 student1, Student2 student2) {
        if (student1.name == student2.name) {
            return Integer.compare(student1.age, student2.age);
        }
        else return student1.name.compareTo(student2.name);
    }
}