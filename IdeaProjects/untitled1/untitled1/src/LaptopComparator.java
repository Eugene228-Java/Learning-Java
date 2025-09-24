//Задачи на компаратор (Comparator)

//25. Создать класс Laptop с полями brand, ram, price.
//Сортировать по цене, затем по RAM.

import java.util.Comparator;

public class LaptopComparator implements Comparator<Laptop> {
   public int compare(Laptop laptop1, Laptop laptop2){
       if (laptop1.price == laptop2.price){
           return Integer.compare(laptop1.ram, laptop2.ram);
       }
       else return Double.compare(laptop1.price, laptop2.price);
   }
}