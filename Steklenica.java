/**
 *		
 * Razred za delo s steklenico
 *
 * @author Cvijetin Lazarevic
 * @version P-15.b
 */
public class Steklenica {
	
	//Deklariramo lastnosti 
	private int volumen; 					//V mililitrih
	private boolean jeOdprta;
	private String vrstaVsebine; 
	private int kolicinaVsebine; 			//V mililitrih			
	
	/**
	 * Konstruktor za inicijalizacijo nove, polne steklenice 
	 *
	 * @param vol Volumen steklenice
	 * @param vrsta Vrsta vsebine
	 */
	public Steklenica(int vol, String vrsta) {
		
		//Izpisemo podatke o steklenici
		System.out.println("ustvarjam steklenico " + vrsta + " z volumnom " + vol + "ml.");
	
		//Incializiramo lastnosti 
		this.volumen = vol;
		this.jeOdprta = false; 
		this.vrstaVsebine = vrsta;
		this.kolicinaVsebine = vol; 
	}
	/**
	 * Metoda za pitje iz steklenice
	 *
	 * @return 			Vrne količino vsebine, ki je ostala v steklenicipo pitju 
	 * @param kolicina  Količina vsebine, ki jo želimo izpiti iz steklenice
	 * @throws	Exception e	V primeru, da je steklenica zaprta, vrze izjemo
	 */	
	 public int izpij (int kolicina) throws Exception {
		 
		 //Izpis 
		 System.out.println ("Iz steklenice " + vrstaVsebine + " pijem " + kolicina + " ml.");
		 
		 //Ce je steklenica odprta
		 if(jeOdprta) {
			 
			 //Spremenimo količino vsebine
			 kolicinaVsebine -= kolicina;

			//Če je količina negativna, popravimo na 0 
			if(kolicinaVsebine < 0) {
					kolicinaVsebine = 0;
			}
			
			
		 }
		 // Sicer, ce je steklenica zaprta
		else {
			
				// Vrze izjemo
				throw new Exception("Ne morem piti iz steklenice " + vrstaVsebine + ", ker je le-ta zaprta.");
		}
		
		 //Izpis
		 System.out.println (" Po pitju je v steklenici " + vrstaVsebine + " še " + kolicinaVsebine + " ml. ");
		 
		 //Vrnemo (novo) količino vsebine
		 return kolicinaVsebine;
		 
	 }
	 
	 /**
	 * Metoda za odpiranje steklenice
	 *
	 * @return Vrne  uspesnost odpiranja 
	 * 
	 * 
	 */	
	 public boolean odpri() {
		 
		 //Ce je steklenica zaprta / ni odprta
		 if(!jeOdprta) {
			 
			 // Odpremo steklenico 
			 jeOdprta = true;
			 System.out.println("Odpiram steklenico " + vrstaVsebine);
			 return true; 
	 }
	 //Ce je steklenica ze odprta
	 else {
		 
		 System.out.println("Steklenica " + vrstaVsebine + " je ze odprta. ");
		 return false; 
	 }
	 
	} 
	/**
	  * Klasicna getter metoda, ki vrne volumen steklenice
	  * @return Volumen steklenice v mililitrih
	  */
	 public int getVolumen() {
		 //Vrne volumen steklenice
		 return volumen;
		}
	 
}
	