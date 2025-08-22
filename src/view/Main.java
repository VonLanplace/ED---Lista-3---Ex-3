package view;

import controller.Inversion;
import java.util.Scanner;

public class Main {
    public static void main(String args[])
    {
        Inversion iv = new Inversion();
        Scanner in = new Scanner(System.in);

        String line = new String();
        while (true) {
            System.out.println("Digite o texto:");
            try {
                line = in.nextLine();
                line.trim();
                in.close();
                break;
            } catch (Exception e) {
                continue;
            }
        }

        line = iv.invert(line);
        System.out.println(line);
    }
}
