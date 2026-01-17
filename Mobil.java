public class Mobil extends Kendaraan {

    public Mobil(String nomorPlat, int lamaParkir) {
        super(nomorPlat, lamaParkir);
    }

    @Override
    public int hitungBiaya() {
        return getLamaParkir() * 5000;
    }

    @Override
    public String getLevel() {
        return "Mobil";
    }
}
