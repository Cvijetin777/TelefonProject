import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/** 
* pozivanje metode poslovne logike 
* 
* @author Cvijetin Lazarevic 
* @version V-36 
*/

public class GlavniProgramGUI extends JFrame implements ActionListener {

    private JTextField txtZnamka;
    private JTextField txtBaterija;
    private JTextField txtSpomin;
    private JCheckBox chkSvetilka;
    private JComboBox<String> cmbTip;

    private JButton btnDodaj;
    private JButton btnPoklici;
    private JButton btnPolni;
    private JButton btnApp;
    private JButton btnSvetilka;

    private JTable tabela;
    private MojModel model;

    private ArrayList<Telefon> telefoni;

    // Razširimo DefaultTableModel
    class MojModel extends DefaultTableModel {

        public MojModel() {
            super(new String[]{"Znamka", "Baterija", "Tip", "Dodatno"}, 0);
        }

        public boolean isCellEditable(int row, int column) {
            return false;
        }
    }

    public GlavniProgramGUI() {

        setTitle("Program za delo s telefoni (GUI)");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        telefoni = new ArrayList<>();

        //  PANEL ZA VNOS 
        JPanel panelVnos = new JPanel(new GridLayout(6, 2));

        panelVnos.add(new JLabel("Znamka:"));
        txtZnamka = new JTextField();
        panelVnos.add(txtZnamka);

        panelVnos.add(new JLabel("Baterija (%):"));
        txtBaterija = new JTextField();
        panelVnos.add(txtBaterija);

        panelVnos.add(new JLabel("Tip:"));
        cmbTip = new JComboBox<>(new String[]{"Osnovni", "Pametni", "Stari"});
        panelVnos.add(cmbTip);

        panelVnos.add(new JLabel("Spomin (GB):"));
        txtSpomin = new JTextField();
        panelVnos.add(txtSpomin);

        panelVnos.add(new JLabel("Ima svetilko:"));
        chkSvetilka = new JCheckBox();
        panelVnos.add(chkSvetilka);

        btnDodaj = new JButton("Dodaj telefon");
        btnDodaj.addActionListener(this);
        panelVnos.add(btnDodaj);

        add(panelVnos, BorderLayout.NORTH);

        //  TABELA 
        model = new MojModel();
        tabela = new JTable(model);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        //  PANEL ZA METODE 
        JPanel panelGumbi = new JPanel();

        btnPoklici = new JButton("Pokliči");
        btnPolni = new JButton("Polni (+20%)");
        btnApp = new JButton("Namesti aplikacijo");
        btnSvetilka = new JButton("Prižgi svetilko");

        btnPoklici.addActionListener(this);
        btnPolni.addActionListener(this);
        btnApp.addActionListener(this);
        btnSvetilka.addActionListener(this);

        panelGumbi.add(btnPoklici);
        panelGumbi.add(btnPolni);
        panelGumbi.add(btnApp);
        panelGumbi.add(btnSvetilka);

        add(panelGumbi, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            // DODAJANJE TELEFONA 
            if (e.getSource() == btnDodaj) {

                String znamka = txtZnamka.getText();
                int baterija = Integer.parseInt(txtBaterija.getText());
                int tip = cmbTip.getSelectedIndex();

                Telefon t = null;
                String tipNaziv = "";
                String dodatno = "-";

                if (tip == 0) {
                    t = new Telefon(znamka, baterija, true);
                    tipNaziv = "Osnovni";
                }
                else if (tip == 1) {
                    int spomin = Integer.parseInt(txtSpomin.getText());
                    t = new PametniTelefon(znamka, baterija, true, spomin);
                    tipNaziv = "Pametni";
                    dodatno = spomin + " GB";
                }
                else if (tip == 2) {
                    boolean svetilka = chkSvetilka.isSelected();
                    t = new StariTelefon(znamka, baterija, true, svetilka);
                    tipNaziv = "Stari";
                    dodatno = svetilka ? "Svetilka" : "Brez svetilke";
                }

                telefoni.add(t);

                model.addRow(new Object[]{
                        znamka,
                        baterija + "%",
                        tipNaziv,
                        dodatno
                });

                return;
            }

            // IZABRANI TELEFON 
            int row = tabela.getSelectedRow();
            if (row < 0) return;

            Telefon t = telefoni.get(row);

            // Poklic
            if (e.getSource() == btnPoklici) {
                t.poklici("123-456");
            }

            // Polnjenje
            if (e.getSource() == btnPolni) {
                t.polni(20);
            }

            // Namestitev aplikacije (samo pametni)
            if (e.getSource() == btnApp && t instanceof PametniTelefon) {
                ((PametniTelefon) t).namestiAplikacijo("NovaApp");
            }

            // Svetilka (samo stari)
            if (e.getSource() == btnSvetilka && t instanceof StariTelefon) {
                ((StariTelefon) t).prizgiSvetilko();
            }

            // Posodobimo baterijo v tabeli
            model.setValueAt(t.baterija + "%", row, 1);

        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new GlavniProgramGUI().setVisible(true);
    }
}