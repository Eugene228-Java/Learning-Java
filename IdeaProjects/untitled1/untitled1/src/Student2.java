// Задачи на коллекции (Collections)

//19. Создай список студентов (Student), добавь их в ArrayList и отсортируй сначала по имени, потом по возрасту.

public class Student2 {
    public String name;
    public int age;

    public Student2(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + age;
    }
}