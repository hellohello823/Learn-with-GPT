public class BusKampus extends Kendaraan {

    public BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " mengangkut " + getKapasitas() + " mahasiswa berkeliling kampus");
    }

    @Override
    public void info() {
        System.out.println("Ini adalah Bus Kampus: " + getNama());
    }
}