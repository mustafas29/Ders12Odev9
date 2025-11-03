package hataOrnekleri;

public class SicaklikIslemleri {

    // Fahrenheit'tan Celsius'a dönüşüm yapan metod
    public static double fahrenheitToCelsius(double fahrenheitDegeri) throws hataOrnekleri.GecersizSicaklikException {

        if (fahrenheitDegeri < -459.67) {
            // Mutlak sıfırın altında bir değer girilmişse hata fırlat
            throw new hataOrnekleri.GecersizSicaklikException("Geçersiz sıcaklık: Mutlak sıfırın altına inilemez!");
        }

        double celsius = (fahrenheitDegeri - 32) * 5 / 9;
        return celsius;
    }
}
