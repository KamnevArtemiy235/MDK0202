import java.util.ArrayList;
import java.util.Scanner;

public class zadanie3 {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nМеню:");
            System.out.println("1. Показать список животных");
            System.out.println("2. Добавить животное");
            System.out.println("3. Удалить животное");
            System.out.println("4. Очистить список");
            System.out.println("5. Проверить наличие животного");
            System.out.println("6. Выход");

            System.out.print("Выберите действие: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    showAnimals(animals);
                    break;
                case 2:
                    addAnimal(animals, scanner);
                    break;
                case 3:
                    removeAnimal(animals, scanner);
                    break;
                case 4:
                    clearList(animals);
                    break;
                case 5:
                    checkAnimal(animals, scanner);
                    break;
                case 6:
                    System.out.println("До свидания!");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        } while (choice != 6);
    }

    private static void showAnimals(ArrayList<String> animals) {
        if (animals.isEmpty()) {
            System.out.println("В зоопарке нет животных");
        } else {
            System.out.println("Список животных в зоопарке:");
            for (String animal : animals) {
                System.out.println("- " + animal);
            }
        }
    }

    private static void addAnimal(ArrayList<String> animals, Scanner scanner) {
        System.out.print("Введите название животного: ");
        String animal = scanner.nextLine();
        animals.add(animal);
        System.out.println(animal + " добавлен в список");
    }

    private static void removeAnimal(ArrayList<String> animals, Scanner scanner) {
        if (animals.isEmpty()) {
            System.out.println("Список уже пуст, удалять нечего");
            return;
        }

        System.out.print("Введите название животного для удаления: ");
        String animal = scanner.nextLine();

        if (animals.contains(animal)) {
            animals.remove(animal);
            System.out.println(animal + " удален из списка");
        } else {
            System.out.println("Животное не найдено в списке");
        }
    }

    private static void clearList(ArrayList<String> animals) {
        if (!animals.isEmpty()) {
            animals.clear();
            System.out.println("Список очищен");
        } else {
            System.out.println("Список уже пуст");
        }
    }

    private static void checkAnimal(ArrayList<String> animals, Scanner scanner) {
        System.out.print("Введите название животного для проверки: ");
        String animal = scanner.nextLine();

        if (animals.contains(animal)) {
            System.out.println("Да, " + animal + " есть в зоопарке");
        } else {
            System.out.println("Нет, " + animal + " нет в зоопарке");
        }
    }
}
