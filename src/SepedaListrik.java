public class SepedaListrik extends Kendaraan {

    public SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " digunakan oleh " + getKapasitas() + " orang secara ramah lingkungan");
    }

    @Override
    public void info() {
        System.out.println("Ini adalah Sepeda Listrik: " + getNama());
    }
}