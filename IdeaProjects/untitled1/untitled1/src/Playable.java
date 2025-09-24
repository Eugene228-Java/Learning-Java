// Задача 20 Создать интерфейс Playable с методом play(). Сделать классы Guitar и Piano, которые его реализуют, и вызвать метод через массив объектов Playable.

interface Playable {
     void play();
}

class Guitar implements Playable{
   public void play(){
        System.out.println("Playing guitar");
    }
}

class Piano implements Playable{
    public void play() {
        System.out.println("Playing piano");
    }
}