/**
  *
  *Razred za delo s telefonom
  */
public class Telefon implements PolnilnaNaprava {

	protected String znamka;
	protected int baterija;
	protected boolean jeVklopljen;

	public Telefon(String znamka, int baterija, boolean vklop) {
		System.out.println("Ustvarjam telefon: " + znamka);

		this.znamka = znamka;
		this.baterija = baterija;
		this.jeVklopljen = vklop;
	}

	public void poklici(String stevilka)
			throws TelefonIzklopljenException, NizkaBaterijaException {

		if (!jeVklopljen) {
			throw new TelefonIzklopljenException("Telefon je izklopljen.");
		}

		if (baterija <= 0) {
			throw new NizkaBaterijaException("Ni baterije.");
		}

		System.out.println(znamka + " kliče " + stevilka);
		baterija -= 10;
		if (baterija < 0) baterija = 0;
	}

	// IMPLEMENTACIJA METODE IZ VMESNIKA
	public void polni(int kolicina) {
		baterija += kolicina;
		if (baterija > 100) baterija = 100;

		System.out.println("Baterija: " + baterija + "%");
	}

	public void vklopi() {
		if (!jeVklopljen) {
			jeVklopljen = true;
			System.out.println("Telefon vklopljen.");
		}
	}

	// lastne izjeme 
	public static class TelefonIzklopljenException extends Exception {
		public TelefonIzklopljenException(String msg) {
			super(msg);
		}
	}

	public static class NizkaBaterijaException extends Exception {
		public NizkaBaterijaException(String msg) {
			super(msg);
		}
	}
}