package freimanis;

import java.io.Serializable;
import java.util.Random;

public abstract class Pokemons implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private String vards;
	private int dzivibas;
	private int limenis;
	private String tips;
	
	Random rand = new Random();
	
	public Pokemons(String vards, int dzivibas, int limenis, String tips) {
		this.vards = vards;
		this.dzivibas = dzivibas;
		this.limenis = limenis;
		this.tips = tips;
	}
	
	//Getter metodes
	
	public String getVards() {
		return vards;
	}
	
	public int getDzivibas() {
		return dzivibas;
	}
	
	public int getLimenis() {
		return limenis;
	}
	
	public String getTips() {
		return tips;
	}
	
	
	//Setter metodes
	
	public void setVards(String vards) {
		this.vards = vards;
	}
	
	public void setDzivibas(int dzivibas) {
		this.dzivibas = Math.max(0, dzivibas);
	}
	
	public void setLimenis(int limenis) {
		if(limenis>=1) {
		this.limenis = limenis;
		}	
	}
	
	//Cīņas metodes
	
	public void uzbrukt(Pokemons pretinieks) {
		int vecasDzivibas = pretinieks.getDzivibas();
		
		pretinieks.setDzivibas(pretinieks.getDzivibas()-this.limenis*(rand.nextInt(16)+15));
		
		System.out.println(this.getVards()+" uzbruka "+pretinieks.getVards()+"\n"+pretinieks.getVards()+" Dzīvības: ♥"+vecasDzivibas+" -> ♥"+pretinieks.getDzivibas());
	}
	
	public void dziedet() {
		int vecasDzivibas = this.getDzivibas();
		
		this.setDzivibas(this.getDzivibas()+(rand.nextInt(11)+15));
		
		System.out.println(this.getVards()+" dziedēja sevi!\n"+this.getVards()+" Dzīvības: ♥"+vecasDzivibas+" -> ♥"+this.getDzivibas());
	}

	public abstract void uzbruktIpass(Pokemons pretinieks);
	
}
