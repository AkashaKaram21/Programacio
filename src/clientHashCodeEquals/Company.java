package clientHashCodeEquals;

import java.util.HashSet;
import java.util.Set;

public class Company {
    private Set<Client> clients;

    public Company(){
        clients = new HashSet<>();
    }
}
