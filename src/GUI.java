import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;

public class GUI {
    private JPanel main;
    private JButton dodajButton;
    private JButton edytujButton;
    private JButton usunButton;
    private JButton zapiszDoPlikuButton;
    private JButton wczytajZPlikuButton;
    private JTable table1;
    private ArrayList <Wypozyczenie> w = new ArrayList<>();

    public GUI() {
        updateTable();
        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DodajEdytujWypozyczenie dialog = new DodajEdytujWypozyczenie();
                dialog.pack();
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
                if(dialog.getW() != null){
                    w.add(dialog.getW());
                    updateTable();
                }
            }
        });
        edytujButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        usunButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        zapiszDoPlikuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                File f1 = new File("C:\\Users\\jszkudlarek\\Desktop\\file.csv");
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(f1));
                    //bufferedWriter.write();
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        wczytajZPlikuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }


    public void updateTable(){
        DefaultTableModel defaultTableModel = (DefaultTableModel) table1.getModel();
//nie dodawać nowego modelu tylko updateować zawartość
        defaultTableModel.addColumn("Imie i nazwisko");
        defaultTableModel.addColumn("Nazwa sprzetu");
        defaultTableModel.addColumn("Liczba dni");
        defaultTableModel.addColumn("Stawka za dzien");

        for(Wypozyczenie w : w){
            defaultTableModel.addRow(new String[]{w.getImieNazwisko(), w.getNazwaSprzetu(), String.valueOf(w.getLiczbaDni()), String.valueOf(w.getStawkaZaDzien())});
        }
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("GUI");
        frame.setContentPane(new GUI().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setPreferredSize(new Dimension(900, 300));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


}
