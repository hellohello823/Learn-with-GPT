public class MobilOperasional extends Kendaraan {

    public MobilOperasional(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " membawa " + getKapasitas() + " staf untuk keperluan kampus");
    }

    @Override
    public void info() {
        System.out.println("Ini adalah Mobil Operasional: " + getNama());
    }
}