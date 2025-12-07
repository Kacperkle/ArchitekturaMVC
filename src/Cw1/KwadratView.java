package Cw1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class KwadratView extends JFrame {

    private JTextField inputField = new JTextField(10);
    private JButton obliczButton = new JButton("Oblicz");
    private JLabel wynikLabel = new JLabel("Wynik: ");

    public KwadratView() {
        super("Kalkulator Kwadratu (MVC)");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setLayout(new FlowLayout());

        add(new JLabel("Podaj liczbę:"));
        add(inputField);
        add(obliczButton);
        add(wynikLabel);
    }

    public String getWejscie() {
        return inputField.getText();
    }

    public void setWynik(String tekst) {
        wynikLabel.setText("Wynik: " + tekst);
    }

    public void addObliczListener(ActionListener listener) {
        obliczButton.addActionListener(listener);
    }
}
