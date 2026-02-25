/**
 *		
 * Razred za prikaz uporabe dedovanja
 *razsirja osnovni razred Steklenica
 *
 * @author Cvijetin Lazarevic
 * @version P-16
 */
 public class PivskaSteklenica extends Steklenica implements AlkoholnaPijaca {
	 
	 // Vse lastanosti in atributi iz nadrazreda se prenesejo 
	 // Deklarirani dodatne lastanosti, ki so skupne le pivskim steklenicam
	 private String znamka; 
	 private double temperatura;
	 private double stopnjaAlkohola; 
	 
	/**
	 * Konstruktor za inicijalizacijo nove pivske steklenice 
	 *
	 * @param v Volumen steklenice
	 * @param z Znamka piva
	 * @param t Začetna temperatura piva
	 * @param s Stopnja alkohola
	 */
	 public PivskaSteklenica(int v, String z, double t, double s) {
		 
		 //Klicemo konstruktor nadrazreda
		 super(v, "Pivo");
		 
		 //Izpisemo 
		 System.out.println("PivskaSteklenica " + z + " ima temperaturo " + t );
		 
		 // Incializiramo dodatne lastnosti razreda
		 znamka = z;
		 temperatura = t;
		 stopnjaAlkohola = s; 
	 }
	 /**
	  * Metoda, predpisana z vmesnikom AlkoholnaPijaca
	  * @return Stopnja alkohola v odstotkih 
	  */
	 public double getStopnjaAlkohola() {
		 //Vrne stopnjo alkohola
		 return stopnjaAlkohola;
		}
	
	 /**
	  * Klasicna getter metoda, ki vrne temperaturo
	  * @return Temperatura v stopnjih celzija
	  */
	 public double getTemperatura() {
		 //Vrne temperaturo
		 return temperatura;
		}
	
	/**
	  * Klasicna getter metoda, ki vrne znamko piva
	  * @return Znamka piva
	  */
	 public String getZnamka() {
		 //Vrne znamko piva
		 return znamka;
		}
	 
}
 