package freimanis;

public abstract class Pokemons {
	private String vards;
	private int dzivibas;
	private int limenis;
	
	public Pokemons(String vards, int dzivibas, int limenis) {
		this.vards = vards;
		this.dzivibas = dzivibas;
		this.limenis = limenis;
	}
	
	public String getVards() {
		return vards;
	}
	
	public int getDzivibas() {
		return dzivibas;
	}
	
	public int getLimenis() {
		return limenis;
	}
	
	public void setVards(String vards) {
		this.vards = vards;
	}
	
	public void setDzivibas(int dzivibas) {
		if(dzivibas>=0) {
		this.dzivibas = dzivibas;
		}
	}
	
	public void setLimenis(int limenis) {
		if(limenis>=1) {
		this.limenis = limenis;
		}
	}
	
}
