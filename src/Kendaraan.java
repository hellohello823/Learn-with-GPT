public abstract class Kendaraan {
    private String nama;
    private int kapasitas;

    public Kendaraan(String nama, int kapasitas) {
        this.nama = nama;
        this.kapasitas = kapasitas;
    }

    public String getNama() {
        return nama;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public abstract void bergerak();
    public abstract void info();
}