public class StariTelefon extends Telefon {

	private boolean imaSvetilko;

	public StariTelefon(String znamka, int baterija, boolean vklop, boolean imaSvetilko) {
		super(znamka, baterija, vklop);
		this.imaSvetilko = imaSvetilko;
	}

	public void prizgiSvetilko() throws TelefonIzklopljenException {

		if (!imaSvetilko) {
			System.out.println("Telefon nima svetilke.");
			return;
		}

		if (!jeVklopljen) {
			throw new TelefonIzklopljenException("Telefon je izklopljen.");
		}

		System.out.println("Svetilka je prižgana.");
	}
}