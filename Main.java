package lab8;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Main{
    private static Queue<Client> clientQueue = new ArrayDeque<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ClientService.initializeDefaultClients(clientQueue);
        showMenu();
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Показать всех клиентов");
            System.out.println("2. Добавить клиента");
            System.out.println("3. Изменить клиента");
            System.out.println("4. Удалить клиента");
            System.out.println("5. Показать клиентов с Audi (отсортировано по алфавиту)");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    ClientService.showAllClients(clientQueue);
                    break;
                case 2:
                    ClientService.addClient(clientQueue, scanner);
                    break;
                case 3:
                    ClientService.editClient(clientQueue, scanner);
                    break;
                case 4:
                    ClientService.removeClient(clientQueue, scanner);
                    break;
                case 5:
                    ClientSorter.showAudiClientsSorted(clientQueue);
                    break;
                case 0:
                    System.out.println("Выход из программы");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
}