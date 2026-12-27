package task17;

import java.util.Scanner;

public class NetflixMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NetflixManager manager = new NetflixManager(sc);
        manager.run();

        sc.close();
    }
}
