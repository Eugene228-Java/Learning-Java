//Задачи на компаратор (Comparator)

//24. Создать класс Song с полем duration.
//Сортировать по длительности.

public class Song {
    double duration;

    public Song(double duration) {
        this.duration = duration;
    }

    public String toString() {
        return String.valueOf(duration);
    }
}