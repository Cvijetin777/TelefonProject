//Uvozimo paket vseh razredov za delo z vhodni-izhodnimi napravami 
import java.io.*;
import java.util.*;

/**
  *	Glavni razred za prikaz delovanja razreda Telefon
  *
  * @author Cvijetin Lazarevic
  * @version V-34
*/

public class GlavniProgram {

	private static BufferedReader in;
	private static ArrayList<Telefon> telefoni;

	public static void main(String[] args) {

		System.out.println("Program za delo s telefoni");

		in = new BufferedReader(new InputStreamReader(System.in));
		telefoni = new ArrayList<>();

		try {

			while (true) {

				// PREKID CE JE PRAZEN VNOS 
				System.out.print("\nVnesi znamko telefona (Enter za konec): ");
				String znamka = in.readLine();

				if (znamka.equals("")) {
					break; // izhod iz zanke
				}

				System.out.print("Vnesi baterijo (%): ");
				int baterija = Integer.parseInt(in.readLine());

				// vprašamo tip telefona
				System.out.print("Tip telefona (1-osnovni, 2-pametni, 3-stari): ");
				int tip = Integer.parseInt(in.readLine());

				Telefon t = null;

				if (tip == 1) {
					t = new Telefon(znamka, baterija, true);
				}
				else if (tip == 2) {
					System.out.print("Vnesi spomin (GB): ");
					int spomin = Integer.parseInt(in.readLine());
					t = new PametniTelefon(znamka, baterija, true, spomin);
				}
				else if (tip == 3) {
					System.out.print("Ali ima svetilko (d/n)? ");
					boolean svetilka = in.readLine().equals("d");
					t = new StariTelefon(znamka, baterija, true, svetilka);
				}

				// dodamo v seznam
				if (t != null) {
					telefoni.add(t);
				}
			}

			// IZPIS SEZNAMA 
			System.out.println("\nVsi vneseni telefoni:");

			for (int i = 0; i < telefoni.size(); i++) {
				System.out.println(
					(i + 1) + ". " +
					telefoni.get(i).znamka +
					" | baterija: " + telefoni.get(i).baterija + "%"
				);
			}

		}
		catch (Exception e) {
			System.out.println("Napaka: " + e);
		}
	}
}