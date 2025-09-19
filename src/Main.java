import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            unosISpremanje();
            double prosjek = prosjekIIspis();
            System.out.println("Prosjek brojeva: " + prosjek);
        } catch (IOException e) {
            System.out.println("Greska: " + e.getMessage());
        }
    }

    public static void unosISpremanje() throws IOException {
        Scanner scan = new Scanner(System.in);
        Writer upis = new FileWriter("brojevi.txt");

        for (int i = 0; i < 10; i++) {
            while (true) {
                try {
                    System.out.println("Upisi " + (i + 1) + ". decimalni broj: ");
                    double broj = Double.parseDouble(scan.nextLine());
                    upis.write(broj + "\n");
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Upisi broj!");
                }
            }
        }
        scan.close();
        upis.close();
    }

    public static double prosjekIIspis() throws IOException {
        Scanner fileScan = new Scanner(new java.io.File("brojevi.txt"));
        double suma = 0;
        int count = 0;

        while (fileScan.hasNextLine()) {
            double broj = Double.parseDouble(fileScan.nextLine());
            suma += broj;
            count++;
        }
        if (count == 0) {
            return 0;
        }

        return suma / count;
    }
}