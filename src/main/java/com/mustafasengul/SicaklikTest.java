package hataOrnekleri;

public class SicaklikTest {
    public static void main(String[] args) {
        System.out.println("Sıcaklık dönüşüm testi başlatılıyor...");

        try {
            double sonuc1 = hataOrnekleri.SicaklikIslemleri.fahrenheitToCelsius(100);
            System.out.println("100°F = " + sonuc1 + "°C");

            // Hata oluşacak değer (Mutlak sıfırın altı)
            double sonuc2 = hataOrnekleri.SicaklikIslemleri.fahrenheitToCelsius(-500);
            System.out.println("-500°F = " + sonuc2 + "°C");

        } catch (hataOrnekleri.GecersizSicaklikException ex) {
            System.out.println("Hata yakalandı: " + ex.getMessage());
        } finally {
            System.out.println("Test tamamlandı.");
        }
    }
}
