//Блок 4. Наследование и полиморфизм
// Задача 15 Создать абстрактный класс Animal с методом sound(). Реализуй классы Dog и Cat, которые переопределяют метод.

abstract class Animal {
    abstract void sound();
}

class Dog extends Animal{
    public void sound(){
        System.out.println("Woof");
    }
}

class Cat extends Animal{
    public void sound(){
        System.out.println("Meow");
    }
}
