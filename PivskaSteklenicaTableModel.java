// Uvozimo vse razrede iz paketa za delo z GUI
import javax.swing.table.*;

/**
 *		
 * Razred za delo s tabelo pivskih steklenic
 * razsirja privzeti razred za tabele
 *
 * @author Cvijetin Lazarevic
 * @version P-20
 */
 public class PivskaSteklenicaTableModel extends DefaultTableModel {
	 
	 /**
	 * Konstruktor, ki ustvarja tabeleo staklenic na mizi 
	 */
	 public PivskaSteklenicaTableModel() {
		 
		 // Poklicemo konstruktor nadrazreda 
		 super();
		 
		 // Dodamo stolpce v tabelo
		 addColumn("Znamka");
		 addColumn("Stopnja alkohola");
		 addColumn("Temperatura");
		 addColumn("Velikost");
		 
		 // Za poskus kar na zacetku postavimo eno steklenico v tabelo
		addPivskaSteklenica(new PivskaSteklenica(500,"Testna znamka",7.0,4.5));
		 
	 }
	 /**
	 *Javna metoda, ki doda pivsko steklenico v tabelo
	 * @param ps Objekt, ki ga dodamo v tabelo
	 */
	 public void addPivskaSteklenica (PivskaSteklenica ps) {
		 
		 // Ustvarimo seznam, nizov, ki predstavlja vrstico tabele
		 Object[] vrstica = new Object[] {ps.getZnamka(), ps.getStopnjaAlkohola(), ps.getTemperatura(), ps.getVolumen()};
		 addRow (vrstica);
	 }
 }