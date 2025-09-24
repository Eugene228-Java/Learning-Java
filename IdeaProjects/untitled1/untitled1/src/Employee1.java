//Задачи на компаратор (Comparator)

//22. Создать класс Employee1 с полями name, salary.
//Сортировать по зарплате, если равны — по имени.

public class Employee1 {
   public String name;
   public double salary;

   public Employee1(String name, double salary){
      this.name = name;
      this.salary = salary;
   }

   public String toString(){
      return name + " " + salary;
   }
}