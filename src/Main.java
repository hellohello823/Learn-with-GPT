import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM KENDARAAN KAMPUS ===");
        System.out.print("Masukkan jumlah kendaraan: ");
        int n = input.nextInt();
        input.nextLine();

        Kendaraan[] daftar = new Kendaraan[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nKendaraan ke-" + (i + 1));
            System.out.println("1. Bus Kampus");
            System.out.println("2. Mobil Operasional");
            System.out.println("3. Sepeda Listrik");
            System.out.println("4. Kendaraan Darurat (Anonymous)");
            System.out.print("Pilih jenis kendaraan: ");
            int pilihan = input.nextInt();
            input.nextLine();

            System.out.print("Masukkan nama kendaraan: ");
            String nama = input.nextLine();

            System.out.print("Masukkan kapasitas: ");
            int kapasitas = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    daftar[i] = new BusKampus(nama, kapasitas);
                    break;
                case 2:
                    daftar[i] = new MobilOperasional(nama, kapasitas);
                    break;
                case 3:
                    daftar[i] = new SepedaListrik(nama, kapasitas);
                    break;
                case 4:
                    daftar[i] = new Kendaraan(nama, kapasitas) {
                        @Override
                        public void bergerak() {
                            System.out.println(getNama() + " bergerak cepat dalam keadaan darurat membawa " + getKapasitas() + " orang");
                        }

                        @Override
                        public void info() {
                            System.out.println("Jenis: Kendaraan Darurat (Anonymous Class)");
                        }
                    };
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Default ke Sepeda Listrik.");
                    daftar[i] = new SepedaListrik(nama, kapasitas);
            }
        }

        System.out.println("\n=== DAFTAR KENDARAAN ===");

        for (int i = 0; i < daftar.length; i++) {
            System.out.println("\n----------------------------");
            System.out.println("Kendaraan ke-" + (i + 1));
            daftar[i].info();
            daftar[i].bergerak();
        }

        System.out.println("\n============================");
    }
}