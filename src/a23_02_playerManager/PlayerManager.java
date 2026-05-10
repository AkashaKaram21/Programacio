package a23_02_playerManager;

import java.util.HashSet;
import java.util.Set;

public class PlayerManager {
    private Set<Player> players;

    public PlayerManager() {
        players = new HashSet<>();
    }

    public void listPlayers() {
        for (Player player : players) {
            System.out.println(player);
        }
    }

    public Player getPlayerByNameSurnameAndAge(String name, String surname, byte age) {
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name) &&
                    player.getSurname().equalsIgnoreCase(surname) &&
                    player.getAge() == age) {
                return player;
            }
        }
        return null;
    }

    public boolean addPlayer(Player player) {
        return players.add(player);
    }

    public boolean updatePlayer(String name, String surname, byte age, Player updatedPlayer) {
        Player player = getPlayerByNameSurnameAndAge(name, surname, age);
        if (player == null) {
            return false;
        }
        player.setHeight(updatedPlayer.getHeight());
        player.setWeight(updatedPlayer.getWeight());
        player.setPoints(updatedPlayer.getPoints());
        return true;
    }

    public boolean removePlayer(String name, String surname, byte age) {
        Player player = getPlayerByNameSurnameAndAge(name, surname, age);
        if (player == null) {
            return false;
        }
        return players.remove(player);
    }

    public Set<Player> getPlayers() {
        return players;
    }
}