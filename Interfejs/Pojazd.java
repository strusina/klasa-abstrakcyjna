public interface Pojazd {
 // Metody interfejsu — brak słowa "abstract", ale są abstrakcyjne domyślnie.
 // Każda klasa implementująca MUSI je zaimplementować.
 void jedz();
 void zatrzymajSie();
 String getNazwa();
 // ── Metoda domyślna (od Java 8) ─────────────────────────────
 // Ma implementację! Klasa implementująca może ją użyć lub nadpisać.
 default void wyswietlStatus() {
 System.out.println("Pojazd: " + getNazwa() + " jest gotowy do jazdy.");
 }
}
