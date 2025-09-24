//Задачи на компаратор (Comparator)

//22. Создать класс Employee1 с полями name, salary.
//Сортировать по зарплате, если равны — по имени.

import java.util.*;

public class Employee1Comparator implements Comparator<Employee1> {

   public int compare(Employee1 employee1, Employee1 employee2){
        if (employee1.salary == employee2.salary){
            return employee1.name.compareTo(employee2.name);
          }
       else return Double.compare(employee1.salary, employee2.salary);
    }
}