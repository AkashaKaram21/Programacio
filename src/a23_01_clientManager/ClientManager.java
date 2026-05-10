package a23_01_clientManager;


import java.util.HashSet;
import java.util.Set;

public class ClientManager {
    private Set<Client> clients;

    public ClientManager() {
        clients = new HashSet<>();
    }

    public Set<Client> getClients() {
        return clients;
    }

    public void listClients() {
        if (clients.isEmpty()) {
            System.out.println("No hay clientes en la lista.");
        } else {
            for (Client client : clients) {
                System.out.println(client);
            }
        }
    }

    public Client getClientByAccountAndDni(String account, String dni) {
        if (account == null || dni == null) {
            return null;
        }

        account = account.toUpperCase();
        dni = dni.toUpperCase();

        for (Client client : clients) {
            if (client.getAccount().toUpperCase().equals(account) &&
                    client.getDni().toUpperCase().equals(dni)) {
                return client;
            }
        }
        return null;
    }

    public boolean addClient(Client client) {
        if (client == null) {
            return false;
        }
        return clients.add(client);
    }

    public boolean updateClient(String account, String dni, Client updatedClient) {
        if (account == null || dni == null || updatedClient == null) {
            return false;
        }

        Client clientToUpdate = getClientByAccountAndDni(account, dni);

        if (clientToUpdate == null) {
            return false;
        }

        clientToUpdate.setName(updatedClient.getName());
        clientToUpdate.setSurname(updatedClient.getSurname());
        clientToUpdate.setPhone(updatedClient.getPhone());
        clientToUpdate.setBalance(updatedClient.getBalance());

        return true;
    }

    public boolean removeClient(String account, String dni) {
        Client clientToRemove = getClientByAccountAndDni(account, dni);

        if (clientToRemove == null) {
            return false;
        }

        return clients.remove(clientToRemove);
    }
}