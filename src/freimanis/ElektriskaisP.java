package freimanis;

public class ElektriskaisP extends Pokemons{

	public ElektriskaisP(String vards, int dzivibas, int limenis) {
		super(vards, dzivibas, limenis, "Elektrisks");
	}

	@Override
	public void uzbruktIpass(Pokemons pretinieks) {
		int vecasDzivibas = pretinieks.getDzivibas();
		
		pretinieks.setDzivibas(pretinieks.getDzivibas()/2);
		
		System.out.println(this.getVards()+" uzbruka "+pretinieks.getVards()+" ar īpašo uzbrukumu ⚡"+"\n"+pretinieks.getVards()+" Dzīvības: ♥"+vecasDzivibas+" -> ♥"+pretinieks.getDzivibas());
	}

}
