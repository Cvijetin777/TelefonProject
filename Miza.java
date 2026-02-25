// Uvozimo vse razrede iz paketa za delo z GUI
import javax.swing.*;
import java.awt.event.*;

/**
 *		
 * Razred za prikaz delovanja graficnega uporabniskega vmesnika
 *
 * @author Cvijetin Lazarevic
 * @version P-18
 */
 public class Miza extends JFrame implements ActionListener{
	 
	 // Deklariramo lastnosti - elemente GUI 
	 private JPanel povrsinaPanel;
	 private JTextField znamkaTextField;
	 private JTextField temperaturaTextField;
	 private JTextField stopnjaAlkoholaTextField;
	 private JButton dodajVelikoPivoButton; 
	 private JButton dodajMaloPivoButton; 
	 
	 private PivskaSteklenicaTableModel modelTabele; 
	 
	 /**
	 * Glavna metoda programa, ki se zažene vedno ob zagonu
	 *
	 * @param args Seznam argumentov iz ukazane vrstice
	 */
	public static void main (String[] args) {
		
		System.out.println("Zaganjam GUI ...");
		
		// Ustvarimo objekt tipa Miza (klicemo konstruktor razreda Miza)
		Miza m = new Miza();
	}
	/**
	 * Konstruktor, ki postavi osnovne lastnosti okna
	 *
	 * 
	 */
	 public Miza() {
		 // Poklicemo konstruktor nadrazreda
		 super(" Miza s pivskimi steklenicami ");
		 
		 // Nastavimo obnasanje krizca [x] tako, da se zapre aplikaicja, ki kliknemo nanj
		 setDefaultCloseOperation(EXIT_ON_CLOSE);
		 
		 // Nastavimo zacetno velikost
		 setSize(800, 600);
		 
		 /***** Inicializiramo elemente GUI *****/
		 // Ustvarimo povrsinu 
		 povrsinaPanel= new JPanel();
		 
		 // Ustvarimo vnosno polje - znamka - 20 znakov in ga dodamo na povrsino 
		 znamkaTextField = new JTextField(20);
		 povrsinaPanel.add(new JLabel("Vnesi znamko piva: "));
		 povrsinaPanel.add(znamkaTextField);
		 
		 // Ustvarimo vnosno polje - temperatura - 5 znakov in ga dodamo na povrsino 
		 temperaturaTextField = new JTextField(5);
		 povrsinaPanel.add(new JLabel("Vnesi temperaturo piva: "));
		 povrsinaPanel.add(temperaturaTextField);
		 
		 // Ustvarimo vnosno polje - stopnja alkohola - 5 znakov in ga dodamo na povrsino 
		 stopnjaAlkoholaTextField = new JTextField(5);
		 povrsinaPanel.add(new JLabel("Vnesi stopnjo alkohola piva: "));
		 povrsinaPanel.add(stopnjaAlkoholaTextField);
		 
		 // Dodamo gumbe za dodajanje pivskih steklenic na seznam
		 dodajVelikoPivoButton = new JButton("Dodaj veliko pivo");
		 dodajVelikoPivoButton.addActionListener(this); 
		 povrsinaPanel.add(dodajVelikoPivoButton);
		 
		 dodajMaloPivoButton = new JButton("Dodaj malo pivo");
		 dodajMaloPivoButton.addActionListener(this); 
		 povrsinaPanel.add(dodajMaloPivoButton);
		 
		 // Dodamo tabelo pivskih steklenic
		 modelTabele = new PivskaSteklenicaTableModel ();
		 povrsinaPanel.add(new JTable(modelTabele));
		 
		 //Dodamo povrsino na okno 
		 add(povrsinaPanel);
		 
		 // Prikazemo okno
		 setVisible(true);
		 
	 }
	 /**
	 * Metoda ki jo predpisuje vmesnik ActionListener
	 * se klice vendo, ko je pritisnjen nek gumb 
	 * @param e Dogodek ob kliku 
	 */ 
	 public void actionPerformed(ActionEvent e) {
		 
		 System.out.println("Bil je pritisnjen gumb..." + e.toString());
		 
		 //Pretvorimo nize iz vnosnih polj v double
		 double sa = Double.parseDouble(stopnjaAlkoholaTextField.getText());
		 double t = Double.parseDouble(temperaturaTextField.getText());
		 
		 //Ustvarimo pivsko steklenico in je dodamo v tabelo 
		 PivskaSteklenica nova = new PivskaSteklenica(500, znamkaTextField.getText(), t, sa);
		 
		 //Pivsko stklenico dodamo v model tabele 
		 modelTabele.addPivskaSteklenica(nova);
	 }
 }