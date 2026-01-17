public class VIP extends Kendaraan {

    public VIP(String nomorPlat, int lamaParkir) {
        super(nomorPlat, lamaParkir);
    }

    @Override
    public int hitungBiaya() {
        return (getLamaParkir() * 8000) + 10000;
    }

    @Override
    public String getLevel() {
        return "VIP";
    }
}
