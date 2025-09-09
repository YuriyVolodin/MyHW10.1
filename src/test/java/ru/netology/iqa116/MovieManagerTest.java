package ru.netology.iqa116;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class MovieManagerTest {

    @Test //Проверка граничного значения 0 (Не добавляем в массив данные о фильме)
    public void shouldNotAddMovie() {
        MovieManager movie = new MovieManager();

        String[] expected = {};
        String[] actual = movie.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //Проверка граничного значения 1 (Добавляем 1 фильм в наш массив)
    public void shouldAddOneMovie() {
        MovieManager movie = new MovieManager();

        movie.addMovie("Бладшот");

        String[] expected = {"Бладшот"};
        String[] actual = movie.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test //Проверка добавления любого количества фильмов
    public void shouldAddFiveMovie() {
        MovieManager movie = new MovieManager();

        movie.addMovie("Бладшот");
        movie.addMovie("Вперед");
        movie.addMovie("Отель <Белград>");
        movie.addMovie("Джентльмены");
        movie.addMovie("Человек-невидимка");

        String[] expected = {"Бладшот", "Вперед", "Отель <Белград>", "Джентльмены", "Человек-невидимка"};
        String[] actual = movie.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test // Проверка вывода 5 последних фильмов в обратном порядке
    public void shouldReturnLastFiveMovies() {
        MovieManager movie = new MovieManager();

        movie.addMovie("Бладшот");
        movie.addMovie("Вперед");
        movie.addMovie("Отель <Белград>");
        movie.addMovie("Джентльмены");
        movie.addMovie("Человек-невидимка");
        movie.addMovie("Тролли. Мировой тур");
        movie.addMovie("Номер один");

        String[] expected = {"Номер один", "Тролли. Мировой тур", "Человек-невидимка", "Джентльмены", "Отель <Белград>" };
        String[] actual = movie.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test // Проверка вывода 5 последних фильмов в обратном порядке если фильмов всего 3
    public void shouldReturnLastThreeMovies() {
        MovieManager movie = new MovieManager();

        movie.addMovie("Бладшот");
        movie.addMovie("Вперед");
        movie.addMovie("Отель <Белград>");


        String[] expected = {"Отель <Белград>", "Вперед", "Бладшот"};
        String[] actual = movie.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test // Проверка вывода 5 последних фильмов в обратном порядке если лимит вывода фильмов всего 3
    public void shouldReturnLastThreeMoviesWithCustomLimit() {
        MovieManager movie = new MovieManager(3);

        movie.addMovie("Бладшот");
        movie.addMovie("Вперед");
        movie.addMovie("Отель <Белград>");
        movie.addMovie("Джентльмены");
        movie.addMovie("Человек-невидимка");

        String[] expected = {"Человек-невидимка", "Джентльмены", "Отель <Белград>" };
        String[] actual = movie.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }
}


