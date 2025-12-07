package Cw1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KwadratController {

    private KwadratModel model;
    private KwadratView view;

    public KwadratController(KwadratModel model, KwadratView view) {
        this.model = model;
        this.view = view;

        this.view.addObliczListener(new ObliczListener());
    }

    class ObliczListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int liczba = Integer.parseInt(view.getWejscie());
                int wynik = model.obliczKwadrat(liczba);

                view.setWynik(String.valueOf(wynik));

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Wprowadź poprawną liczbę całkowitą!",
                        "Błąd danych",
                        JOptionPane.ERROR_MESSAGE);

                view.setWynik("BŁĄD");
            }
        }
    }
}
