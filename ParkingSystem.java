import java.util.Scanner;

public class ParkingSystem {

    static int slotMotor = 10;
    static int slotMobil = 8;
    static int slotVIP = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulang;

        do {
            System.out.println("DAFTAR SLOT PARKIR KENDARAAN:");
            System.out.println("Slot Motor : " + slotMotor);
            System.out.println("Slot Mobil : " + slotMobil);
            System.out.println("Slot VIP   : " + slotVIP);

            System.out.println("\n=== SMART PARKING SYSTEM ===");
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.println("3. VIP");
            System.out.print("Pilih jenis parkir kendaraan: ");
            int pilihan = input.nextInt();

            input.nextLine();

            System.out.print("Masukkan nomor plat: ");
            String plat = input.nextLine();

            System.out.print("Lama parkir (jam): ");
            int jam = input.nextInt();

            Kendaraan kendaraan = null;

            switch (pilihan) {
                case 1:
                    if (slotMotor > 0) {
                        kendaraan = new Motor(plat, jam);
                        slotMotor--;
                    } else {
                        System.out.println("Slot motor penuh!");
                    }
                    break;

                case 2:
                    if (slotMobil > 0) {
                        kendaraan = new Mobil(plat, jam);
                        slotMobil--;
                    } else {
                        System.out.println("Slot mobil penuh!");
                    }
                    break;

                case 3:
                    if (slotVIP > 0) {
                        kendaraan = new VIP(plat, jam);
                        slotVIP--;
                    } else {
                        System.out.println("Slot VIP penuh!");
                    }
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

            if (kendaraan != null) {
                System.out.println("\n--- STRUK PARKIR ---");
                System.out.println("Plat Nomor : " + kendaraan.getNomorPlat());
                System.out.println("Level      : " + kendaraan.getLevel());
                System.out.println("Biaya      : Rp " + kendaraan.hitungBiaya());
            }

            System.out.print("\nInput kendaraan lagi? (y/n): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        System.out.println("\nProgram selesai.");
        input.close();
    }
}
