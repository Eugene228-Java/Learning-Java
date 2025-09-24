//Задачи на компаратор (Comparator)

//23. Создать класс Product с полями name, price.
//Сортировать по цене (возрастание).

import java.util.*;

     public class ProductComparator implements Comparator<Product>{
          public int compare(Product product1, Product product2){
               return Double.compare(product1.price, product2.price);
          }
     }