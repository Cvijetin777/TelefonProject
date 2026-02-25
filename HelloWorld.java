//Uvozimo paket vseh razredov za delo z vhodni-izhodnimi napravami 
import java.io.*;

//Uvozimo paket  vseh razredov s sistemskih pripomocki 
import java.util.*;

/**
 *		
 * Razred za prikaz delovanja objektno orientiranega programiranja
 *
 * @author Cvijetin Lazarevic
 * @version P-18
 */
public class HelloWorld {
	
	//Deklariramo lastnost za branje vhoda iz konzole - tipkovnice
	private static BufferedReader in;
	
	// Deklariramo lastnost - seznam objektov tipa PivskaSteklenica
	private static ArrayList <PivskaSteklenica> pivskeSteklenice; 
	
	/**
	 * Glavna metoda programa, ki se zažene vedno ob zagonu
	 *
	 * @param args Seznam argumentov iz ukazane vrstice
	 */
	public static void main (String[] args) {
		
		//Izpisemo pozdrav v konzolo
		System.out.println("Pozdravljen, Svet!");
		
		// Inciliziramo lastnost - seznam pivskih steklenic
		pivskeSteklenice = new ArrayList<>();
		
		/** Preberemo znamko naslednjega piva iz konzole **/
		// Deklariramo in inciliaziramo razlicne objekte tipa Steklenica
		Steklenica plastenkaVode = new Steklenica(500, "Voda");
		Steklenica maloPivo = new Steklenica (330, "Pivo Union");
		
		//Deklariramo in inciliaziramo objekte podrazreda
		PivskaSteklenica laskoPivo = new PivskaSteklenica(500, "Laško", 8, 4.5);
		System.out.println("Pivo ima " + laskoPivo.getStopnjaAlkohola() + "% alkohola");
		
		//objekt Lasko pivo dodamo na seznam pivskih steklenic
		pivskeSteklenice.add(laskoPivo);
		
		// Odpremo pivo
		maloPivo.odpri();
		
		//Poskusimo narediti pozirek piva
		try {
				maloPivo.izpij(200);
				laskoPivo.izpij(150);
		}
		// Ce iz steklenice ne moremo piti 
	catch(Exception e) {
		System.out.println("Prislo je do izjeme pri pitju iz steklenice.");
		maloPivo.odpri();
		laskoPivo.odpri(); 
	}
		
		/** Preberemo znamko naslednjega piva iz konzole **/
		
		//Inciliziramo lastnost in 
		// Kot vhodni parametar prejme nov anonimni objekt InputStreamReader
		in = new BufferedReader(new InputStreamReader(System.in));
		
		// Poskusimo prebrati s tipkovnice
		try {
			
			// Deklariramo in inciliaziramo spremenljivke za lastnosti pivske steklenice
			String znamka = "";
			int volumen = 0; 
			double temperatura = 22; 
			double stopnjaAlkohola= 4;
			
			//Preberemo znamko piva iz konzole
			System.out.print("Vnesi znamko piva: ");
			
			//metoda readLine iz razreda BufferedReader v primeru napake lahko vrze izjemo
			znamka = in.readLine();
			
			System.out.println("Dodajam pivsko steklenico znamke " + znamka);
			
			System.out.print("Je pivo veliko(d/n)?");
			// Primjerjamo vsebino niza iz tipkovnice z vsebino staticnega niza "d" 
			if (in.readLine().equals("d")) {
				volumen = 500;
				
			}
			else {
				volumen = 330; 
			}
			// Klicemo staticno metodo parseDouble razreda Double, ki prejme String in vrne double
			System.out.print("Vnesi temperaturo: ");
			temperatura = Double.parseDouble(in.readLine());
			
			// Klicemo staticno metodo parseDouble razreda Double, ki prejme String in vrne double
			System.out.print("Vnesi stopnjo alkohola:: ");
			stopnjaAlkohola = Double.parseDouble(in.readLine());
			
			//Ustvarimo novo pivsko steklenico in jo dodamo na seznam 
//			PivskaSteklenica novaFlasa = new PivskaSteklenica(volumen, znamka, temperatura, stopnjaAlkohola);
			pivskeSteklenice.add(new PivskaSteklenica(volumen, znamka, temperatura, stopnjaAlkohola));
		}
		// Ulovimo in obravnavamo izjemo, ki jo lahko vrze metoda readLine
		// Kot vhodni parametar prejme objekt razreda Exception
		catch(Exception e) {
			
			System.out.println("Izjema pri branju podatkov o steknici piva: " + e);
			
		}
		try {  
			// Iz vsake steklenice na seznamu napravimo en pozirek
			for (int c=0; c<pivskeSteklenice.size(); c++) {
			
				// Za vsak slucaj najprej odrepmo in nato naredimo pozirek iz trenute steklenice
				pivskeSteklenice.get(c).odpri();
				pivskeSteklenice.get(c).izpij(50);
			
			}
		}
		catch(Exception e) {
			System.out.println ("Tezava pri pirju iz steklenice v seznamu " + e);
		}
		
	}
}	