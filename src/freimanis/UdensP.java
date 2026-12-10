package freimanis;

public class UdensP extends Pokemons{
	public UdensP(String vards, int dzivibas, int limenis) {
		super(vards, dzivibas, limenis, "Ūdens");
	}

	@Override
	public void uzbruktIpass(Pokemons pretinieks) {
		int vecasDzivibas = pretinieks.getDzivibas();
		
		pretinieks.setDzivibas(pretinieks.getDzivibas()-this.getLimenis()*(rand.nextInt(21)+30));
		
		System.out.println(this.getVards()+" uzbruka "+pretinieks.getVards()+" ar īpašo uzbrukumu 💧"+"\n"+pretinieks.getVards()+" Dzīvības: ♥"+vecasDzivibas+" -> ♥"+pretinieks.getDzivibas());
		
	}

}
