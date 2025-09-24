//Задачи на компаратор (Comparator)

//24. Создать класс Song с полем duration.
//Сортировать по длительности.

import java.util.*;

public class SongComparator implements Comparator<Song> {
    public int compare(Song song1, Song song2){
          return Double.compare(song1.duration, song2.duration);
      }
}