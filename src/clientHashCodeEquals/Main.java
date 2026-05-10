package clientHashCodeEquals;

public class Main {
    public static void main(String[] args) {

        Client cl1 = new Client("Anna1", "00001", (byte)10, 2001);
        Client cl2 = new Client("Anna2", "00002", (byte)20, 2002);
        Client cl3 = new Client("Anna3", "00003", (byte)30, 2003);
        Client cl4 = new Client("Anna4", "00004", (byte)40, 2004);
        Client cl5 = new Client("Anna5", "00005", (byte)50, 2005);

        Client c16 = new Client("Anna5"," ",(byte)50,0);


    }
}
