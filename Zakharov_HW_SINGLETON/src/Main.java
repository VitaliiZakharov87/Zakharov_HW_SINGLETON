import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.log("Запускаем программу");
        System.out.println("Приветствую тебя, Путник!");
        logger.log("Просим пользователя ввести входные данные для списка");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер списка: ");
        int N = scanner.nextInt();
        System.out.print("Введите верхнюю границу для значений: ");
        int M = scanner.nextInt();


        logger.log("Создаём и наполняем список");
        Random random = new Random();
        List<Integer> randomList = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            randomList.add(random.nextInt(M));
        }
        System.out.print("Вот случайный список: ");
        for (int i = 0; i < N; i++) {
            System.out.print(randomList.get(i) + " ");
        }
        System.out.println();


        logger.log("Просим пользователя ввести входные данные для фильтрации");

        System.out.print("Введите порог для фильтра: ");
        int treshold = scanner.nextInt();
        logger.log("Запускаем фильтрацию");
        Filter filter = new Filter(treshold);
        List<Integer> filteredList = filter.filterOut(randomList);
        logger.log("Прошло фильтр " + filteredList.size() + " элемента из " + N);
        logger.log("Выводим результат на экран");

        System.out.print("Отфильтрованный список: ");
        for (int i = 0; i < filteredList.size(); i++) {
            System.out.print(filteredList.get(i) + " ");
        }
        System.out.println();
        logger.log("Завершаем программу");

    }
}