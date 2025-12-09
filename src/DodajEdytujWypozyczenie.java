import javax.swing.*;
import java.awt.event.*;

public class DodajEdytujWypozyczenie extends JDialog {
    private JPanel contentPane;
    private JPanel main;
    private JTextField imieNazwiskoTF;
    private JTextField nazwaSprzetuTF;
    private JTextField liczbaDniTF;
    private JTextField stawkaZaDzienTF;
    private JButton zapiszButton;
    private JButton anulujButton;
    private Wypozyczenie w;

    public Wypozyczenie getW() {
        return w;
    }

    public DodajEdytujWypozyczenie() {
        setContentPane(contentPane);
        setModal(true);

        zapiszButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int imieNazwiskolength = imieNazwiskoTF.getText().length();
                if(imieNazwiskolength < 2){
                    System.out.println("za krótkie!");
                }

                if(nazwaSprzetuTF.getText().isEmpty()){
                    System.out.println("nazwa sprzetu nie moze byc puste");
                }

                if(Integer.parseInt(liczbaDniTF.getText()) <= 0 || liczbaDniTF.getText() == ""){
                    System.out.println("liczba dni musi być większa od zera");
                }

                if(Double.parseDouble(stawkaZaDzienTF.getText()) < 1){
                    System.out.println("Stawka ma być powyżej 1");
                }

                w = new Wypozyczenie(imieNazwiskoTF.getText(), nazwaSprzetuTF.getText(), liczbaDniTF.getText(), stawkaZaDzienTF.getText());

                dispose();
            }
        });



        anulujButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();

            }
        });

        imieNazwiskoTF.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);

            }
        });

        nazwaSprzetuTF.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);

            }
        });

        liczbaDniTF.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
            }
        });

        stawkaZaDzienTF.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
            }
        });

    }

}
