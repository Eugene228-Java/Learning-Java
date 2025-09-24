// Задача 19 Создать интерфейс Flyable с методом fly(). Реализовать его в классе Bird.

interface Flyable {
    void fly();
}

class Bird implements Flyable {
   public void fly(){
        System.out.println("Bird is flying");
    }
}