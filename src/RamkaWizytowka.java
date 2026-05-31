import javax.swing.*;
import java.awt.*;

public class RamkaWizytowka {
    public static void main(String[] args) {

        JFrame okno = new JFrame("Miłosz iwanaszko");

        okno.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        okno.setVisible(true);

        okno.setLocationRelativeTo(null);

        okno.setSize(600, 150);

        okno.getContentPane().setBackground(new Color(50, 100, 50));

    }
}


/*Zadanie 1: RamkaWizytowka.
        Utwórz aplikację, która otwiera ramkę z tytułem Twoje imię i nazwisko. Ustaw jej
rozmiar na 600x150. Kolor tła ramki ustaw na kolor ciemnoszary lub ciemnozielony
        (Color.DARK_GRAY) lub użyj klasy Color i jej konstruktora RGB np. new Color(50, 100, 50)).

 */