public class Motor extends Kendaraan {

    public Motor(String nomorPlat, int lamaParkir) {
        super(nomorPlat, lamaParkir);
    }

    @Override
    public int hitungBiaya() {
        return getLamaParkir() * 2000;
    }

    @Override
    public String getLevel() {
        return "Motor";
    }
}
