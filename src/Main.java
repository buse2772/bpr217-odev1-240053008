public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Odev 1 | Busenur Yalcin | 240053008");

        Oda oda1 = new Oda(101, "Tek", 1, 1500.0);
        Oda oda2 = new Oda(204, "Çift", 2, 2500.0);
        Oda oda3 = new Oda(305, "Aile", 4, 4000.0);

        Misafir misafir1 = new Misafir("Ahmet", "Kaya", "05551234567");
        Misafir misafir2 = new Misafir("Elif", "Demir", "5329876543");

        Rezervasyon rez1 = new Rezervasyon(misafir1, oda2, 2, 8);
        Rezervasyon rez2 = new Rezervasyon(misafir2, oda2, 2, 3);
        Rezervasyon rez3 = new Rezervasyon(misafir1, oda3, 3, 4);

        oda1.bilgiYazdir();
        oda2.bilgiYazdir();
        oda3.bilgiYazdir();

        rez1.ozetYazdir();
        rez2.ozetYazdir();
        rez3.ozetYazdir();

        System.out.println("Fiyat guncellemeden once rez1 ucret: " + rez1.toplamUcret());
        System.out.println("Fiyat guncellemeden once rez2 ucret: " + rez2.toplamUcret());

        oda2.fiyatGuncelle(20);

        System.out.println("Fiyat guncellemeden sonra rez1 ucret: " + rez1.toplamUcret());
        System.out.println("Fiyat guncellemeden sonra rez2 ucret: " + rez2.toplamUcret());

        //Misafir hataliDeneme1 = new Misafir("Can", "Yilmaz", "055512345678");
       //  Rezervasyon hataliDeneme2 = new Rezervasyon(misafir2, oda1, 2, 2);
    }
}