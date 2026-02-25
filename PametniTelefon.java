public class PametniTelefon extends Telefon {

	private int spomin;

	// lasna izjema samo za pametni telefon
	public static class NiSpominaException extends Exception {
		public NiSpominaException(String msg) {
			super(msg);
		}
	}

	public PametniTelefon(String znamka, int baterija, boolean vklop, int spomin) {
		super(znamka, baterija, vklop);
		this.spomin = spomin;
	}

	public void namestiAplikacijo(String ime)
			throws TelefonIzklopljenException, NiSpominaException {

		if (!jeVklopljen) {
			throw new TelefonIzklopljenException("Telefon je izklopljen.");
		}

		if (spomin <= 0) {
			throw new NiSpominaException("Ni dovolj spomina.");
		}

		System.out.println("Nameščam aplikacijo: " + ime);
		spomin -= 1;
	}
}