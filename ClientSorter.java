package lab8;

import java.util.*;

public class ClientSorter {
    public static List<Client> getSortedAudiClients(Queue<Client> clients) {

        if (clients == null || clients.isEmpty()) {
            System.out.println("Очередь клиентов не инициализирована.");
            return new ArrayList<>();
        }

        List<Client> allAudiClients = new ArrayList<>();

        for (Client client : clients) {
            if (client != null && "Audi".equalsIgnoreCase(client.getCarBrand())) {
                allAudiClients.add(client);
            }
        }

        if (!allAudiClients.isEmpty()) {

            Collections.sort(allAudiClients, new Comparator<Client>() {
                @Override
                public int compare(Client c1, Client c2) {
                    return c1.getFullName().compareToIgnoreCase(c2.getFullName());
                }
            });
        }
        return allAudiClients;
    }

    public static void showAudiClientsSorted(Queue<Client> clients) {
        System.out.println("\nКЛИЕНТЫ С AUDI (ОТСОРТИРОВАНЫ ПО АЛФАВИТУ)");

        List<Client> sortedAudiClients = getSortedAudiClients(clients);

        if (sortedAudiClients.isEmpty()) {
            System.out.println("Клиентов с автомобилями Audi не найдено.");
            return;
        }

        for (int i = 0; i < sortedAudiClients.size(); i++) {
            System.out.println("\n[" + (i + 1) + "] " + sortedAudiClients.get(i));
        }
        System.out.println("Всего клиентов с Audi: " + sortedAudiClients.size());
    }

}