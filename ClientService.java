package lab8;

import java.util.*;

public class ClientService {

    public static void initializeDefaultClients(Queue<Client> clients) {

        Client[] clientsArray = {
                new Client("Иванов Иван Иванович", new Address("Ленина", 10, 25), "Audi"),
                new Client("Петров Петр Петрович", new Address("Пушкина", 5, 12), "BMW"),
                new Client("Сидорова Анна Сергеевна", new Address("Гагарина", 15, 8), "Audi"),
                new Client("Козлов Дмитрий Владимирович", new Address("Советская", 20, 45), "Mercedes"),
                new Client("Смирнова Ольга Николаевна", new Address("Мира", 8, 33), "Audi"),
                new Client("Федоров Алексей Игоревич", new Address("Кирова", 12, 17), "Toyota"),
                new Client("Николаева Мария Петровна", new Address("Лесная", 3, 9), "Audi"),
                new Client("Васильев Сергей Александрович", new Address("Центральная", 25, 21), "Volkswagen"),
                new Client("Павлова Елена Викторовна", new Address("Юбилейная", 18, 14), "Audi"),
                new Client("Алексеев Андрей Олегович", new Address("Школьная", 7, 29), "Skoda"),
                new Client("Орлова Татьяна Дмитриевна", new Address("Садовая", 11, 5), "Audi"),
                new Client("Морозов Игорь Сергеевич", new Address("Набережная", 30, 38), "Hyundai"),
                new Client("Волкова Ирина Анатольевна", new Address("Парковая", 4, 16), "Audi"),
                new Client("Тарасов Виктор Николаевич", new Address("Октябрьская", 22, 27), "Kia"),
                new Client("Белова Светлана Михайловна", new Address("Молодежная", 9, 11), "Audi"),
                new Client("Григорьев Артем Васильевич", new Address("Спортивная", 14, 3), "Audi"),
                new Client("Ковалева Юлия Олеговна", new Address("Заречная", 6, 19), "Ford"),
                new Client("Семенов Павел Дмитриевич", new Address("Луговая", 17, 7), "Audi"),
                new Client("Фролова Екатерина Игоревна", new Address("Солнечная", 2, 22), "Honda"),
                new Client("Данилов Максим Сергеевич", new Address("Рабочая", 11, 14), "Audi")
        };

        for (Client client : clientsArray) {
            clients.offer(client);
        }

    }

    public static void showAllClients(Queue<Client> clients) {
        System.out.println("\nСПИСОК КЛИЕНТОВ");
        if (clients == null || clients.isEmpty()) {
            System.out.println("Очередь клиентов пуста.");
            return;
        }

        int index = 1;
        for (Client client : clients) {
            System.out.println("\n[" + (index++) + "] " + client);
        }
    }

    public static void addClient(Queue<Client> clients, Scanner scanner) {
        Client newClient = createClientFromConsole(scanner);
        clients.offer(newClient);
        System.out.println("Клиент '" + newClient.getFullName() + "' добавлен");
    }

    public static Client createClientFromConsole(Scanner scanner) {
        System.out.println("\nДОБАВЛЕНИЕ НОВОГО КЛИЕНТА");

        Client client = new Client();
        Address address = new Address();

        System.out.print("Введите ФИО: ");
        client.setFullName(scanner.nextLine());

        System.out.print("Введите улицу: ");
        address.setStreet(scanner.nextLine());

        int house = readPositiveInt(scanner, "Введите номер дома: ");
        address.setHouse(house);

        int apartment = readPositiveInt(scanner, "Введите номер квартиры: ");
        address.setApartment(apartment);

        System.out.print("Введите марку автомобиля: ");
        client.setCarBrand(scanner.nextLine());

        client.setAddress(address);

        return client;
    }

    public static void editClient(Queue<Client> clients, Scanner scanner) {
        if (clients.isEmpty()) {
            System.out.println("Нет клиентов для редактирования");
            return;
        }

        showAllClients(clients);
        int index = readClientIndex(scanner, clients.size(),
                "Выберите номер клиента для изменения: ");

        Iterator<Client> iterator = clients.iterator();
        int currentIndex = 0;
        Client clientToEdit = null;

        while (iterator.hasNext()) {
            Client current = iterator.next();
            if (currentIndex == index) {
                clientToEdit = current;
                break;
            }
            currentIndex++;
        }

        if (clientToEdit != null) {
            editClientFromConsole(clientToEdit, scanner);
            System.out.println("Клиент '" + clientToEdit.getFullName() + "' изменен");
        }
    }


    private static void editClientFromConsole(Client client, Scanner scanner) {
        System.out.println("\nРЕДАКТИРОВАНИЕ КЛИЕНТА");
        System.out.println("Текущие данные: " + client);

        System.out.print("Введите новое ФИО (текущее: " + client.getFullName() + "): ");
        String fullName = scanner.nextLine();
        if (!fullName.trim().isEmpty()) {
            client.setFullName(fullName);
        }

        System.out.print("Введите новую улицу (текущая: " + client.getAddress().getStreet() + "): ");
        String streetInput = scanner.nextLine();

        Address currentAddress = client.getAddress();
        boolean addressChanged = false;

        if (!streetInput.trim().isEmpty()) {
            currentAddress.setStreet(streetInput);
            addressChanged = true;
        }

        int currentHouse = currentAddress.getHouse();
        int newHouse = readOptionalInt(scanner, "Введите новый номер дома (текущий: " +
                currentHouse + "): ", currentHouse);

        if (newHouse != currentHouse) {
            currentAddress.setHouse(newHouse);
            addressChanged = true;
        }

        int currentApartment = currentAddress.getApartment();
        int newApartment = readOptionalInt(scanner, "Введите новый номер квартиры (текущий: " +
                currentApartment + "): ", currentApartment);

        if (newApartment != currentApartment) {
            currentAddress.setApartment(newApartment);
            addressChanged = true;
        }

        if (addressChanged) {
            System.out.println("Адрес обновлен.");
        }

        System.out.print("Введите новую марку автомобиля (текущая: " + client.getCarBrand() + "): ");
        String carBrand = scanner.nextLine();
        if (!carBrand.trim().isEmpty()) {
            client.setCarBrand(carBrand);
        }
    }

    public static void removeClient(Queue<Client> clients, Scanner scanner) {
        if (clients.isEmpty()) {
            System.out.println("Нет клиентов для удаления");
            return;
        }

        showAllClients(clients);

        int index = readClientIndex(scanner, clients.size(),
                "Выберите номер клиента для удаления: ");
        Client removedClient = removeClientByIndex(clients, index);

        if (removedClient != null) {
            System.out.println("Клиент '" + removedClient.getFullName() + "' удален");
        } else {
            System.out.println("Клиент не найден");
        }
    }

    private static Client removeClientByIndex(Queue<Client> clients, int index) {

        if (clients == null || index < 0 || index >= clients.size()) {
            return null;
        }

        Iterator<Client> iterator = clients.iterator();
        int currentIndex = 0;
        Client clientToRemove = null;

        while (iterator.hasNext()) {
            Client current = iterator.next();
            if (currentIndex == index) {
                clientToRemove = current;
                break;
            }
            currentIndex++;
        }

        if (clientToRemove != null) {
            Queue<Client> newQueue = new ArrayDeque<>();
            for (Client client : clients) {
                if (client != clientToRemove) {
                    newQueue.offer(client);
                }
            }
            clients.clear();
            clients.addAll(newQueue);
        }

        return clientToRemove;
    }


    private static int readPositiveInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value > 0) {
                    return value;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Неверный ввод. Введите положительное число.\n");
        }
    }

    private static int readClientIndex(Scanner scanner, int maxIndex, String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int index = scanner.nextInt() - 1;
                scanner.nextLine();
                if (index >= 0 && index < maxIndex) {
                    return index;
                }
            } else {
                scanner.nextLine();
            }
            System.out.println("Неверный номер. Допустимо: 1-" + maxIndex);
        }
    }

    private static int readOptionalInt(Scanner scanner, String message, int currentValue) {
        System.out.print(message);

        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Неверный ввод. Сохранено текущее значение: " + currentValue);
            return currentValue;
        }

        int newValue = scanner.nextInt();
        scanner.nextLine();

        if (newValue <= 0) {
            System.out.println("Число должно быть положительным. Сохранено текущее значение: " + currentValue);
            return currentValue;
        }

        if (newValue == currentValue) {
            System.out.println("Значение не изменено: " + currentValue);
            return currentValue;
        }

        System.out.println("Установлено новое значение: " + newValue);
        return newValue;
    }
}
