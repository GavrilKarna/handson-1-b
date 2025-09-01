import java.util.Scanner;

public class inputdemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukan nama anda: ");
        String nama = scanner.nextLine();

        System.out.println("Masukan umur anda: ");
        int umur = scanner.nextInt();
        System.out.println("Halo " + nama + ", umur anda: " + umur + " tahun ");
    }
}
