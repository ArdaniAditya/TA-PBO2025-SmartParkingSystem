public abstract class Kendaraan {
    private String nomorPlat;
    private int lamaParkir;

    public Kendaraan(String nomorPlat, int lamaParkir) {
        this.nomorPlat = nomorPlat;
        this.lamaParkir = lamaParkir;
    }

    public String getNomorPlat() {
        return nomorPlat;
    }

    public int getLamaParkir() {
        return lamaParkir;
    }

    // Penerapan Polimorfisme
    public abstract int hitungBiaya();

    public abstract String getLevel();
}
