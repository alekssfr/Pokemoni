package freimanis;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Pokedatnis {
	
	// Metode pokemona saraksta izprintēšanai
	public static void pokemonuSaraksts(ArrayList<Pokemons> pokemoniArr) {

		if(pokemoniArr.size()==0) {
			System.out.println("Nav pokemonu\n++++++");
		}else {
		
	    System.out.println("Pokemonu saraksts\n");

	    for (int i = 0; i < pokemoniArr.size(); i++) {

	        System.out.println(
	            (i + 1) + ".\nVārds: " + pokemoniArr.get(i).getVards()
	            + "\nDzīvības: " + pokemoniArr.get(i).getDzivibas()
	            + "\nLīmenis: " + pokemoniArr.get(i).getLimenis()
	            + "\nTips: " + pokemoniArr.get(i).getTips()
	            + "\n+++++++++++++++++++++"
	            
	        );
	    }
		}
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int izvele;
		ArrayList<Pokemons> pokemoniArr = new ArrayList<>();
		String visiPokemoni[][] = {
				{"Pikachu", "Elektrisks"}, {"Raichu", "Elektrisks"}, {"Squirtle", "Ūdens"}, {"Vaporeon", "Ūdens"}
				};
		Random rand = new Random();
		
		do {
			System.out.println("Izvēles\n0-Iziet\n1-Izveidot pokemonu\n2-Apskatīt atribūtus\n3-Cīnīties");
		izvele = scan.nextInt();
		switch(izvele) {
		
		// Izveidot pokemonu
		case 1:
			
			int pokemonaIzvele;
			
			do {
				System.out.println("\nIzvēlies pokemonu\n0 - Atgriezties");
				
				for(int i = 0; i < visiPokemoni.length; i++) {
					System.out.println((i+1) + " - Vārds: " + visiPokemoni[i][0]
						+ " | Tips: " + visiPokemoni[i][1]);
				}
				
				pokemonaIzvele = scan.nextInt();
				
				if(pokemonaIzvele >= 1 && pokemonaIzvele <= visiPokemoni.length) {
					
					String vards = visiPokemoni[pokemonaIzvele-1][0];
					String tips = visiPokemoni[pokemonaIzvele-1][1];
					
					switch(tips) {
					
					case "Elektrisks":
						pokemoniArr.add(new ElektriskaisP(vards, 150, 1));
						break;
						
					case "Ūdens":
						pokemoniArr.add(new UdensP(vards, 200, 1));
						break;
					}
					
					System.out.println(vards + " izveidots!");
				}
				
			}while(pokemonaIzvele != 0);
				
			break;
		
		// Apskatit pokemonu	
		case 2:
			pokemonuSaraksts(pokemoniArr);
			break;
		
		// Cīnīties
		case 3:
			
			//Pokemona izvēle
			if(pokemoniArr.size()<2) {
				System.out.println("Izveido vismaz 2 pokemonus!\n++++++++++");
				break;
			}
			
			int speletajaPok;
			int pretiniekaPok;
			
			pokemonuSaraksts(pokemoniArr);
			
			do {
			System.out.println("Izvēlies savu pokemonu (skaitlis):");
			speletajaPok = scan.nextInt();
			}while(speletajaPok<1 || speletajaPok>pokemoniArr.size());
			
			
			do {
			System.out.println("Izvēlies pretinieka pokemonu (skaitlis):");
			pretiniekaPok = scan.nextInt();
			if(pretiniekaPok==speletajaPok) {
				System.out.println("Pokemons jau izvēlēts!");
			}
			}while(pretiniekaPok==speletajaPok || pretiniekaPok<1 || pretiniekaPok>pokemoniArr.size());
			
			
			//Cīņas loģika
			int cinasDarbiba;
			int pretiniekaDarbiba;
			
			do {
				
				// Speletaja izvēle
				System.out.println("\nCīņas darbības\n++++++++\n1-Uzbrukt "
				+pokemoniArr.get(pretiniekaPok-1).getVards()+
				"\n2-Dziedēt savu pokemonu\n3-Uzbrukt "
				+pokemoniArr.get(pretiniekaPok-1).getVards()+" ar īpašo uzbrukumu");
				
				cinasDarbiba = scan.nextInt();
				
				switch(cinasDarbiba) {
				
				case 1:
					pokemoniArr.get(speletajaPok-1).uzbrukt(pokemoniArr.get(pretiniekaPok-1));
					break;
					
				case 2:
					pokemoniArr.get(speletajaPok-1).dziedet();
					break;
					
				case 3:
					pokemoniArr.get(speletajaPok-1).uzbruktIpass(pokemoniArr.get(pretiniekaPok-1));
					break;
					
				}
				
				//Pretinieka izvēle (random)
			
			if(pokemoniArr.get(pretiniekaPok-1).getDzivibas()>0) {
				
			pretiniekaDarbiba = rand.nextInt(3)+1;
			
			if(pretiniekaDarbiba==1) {
				pokemoniArr.get(pretiniekaPok-1).uzbrukt(pokemoniArr.get(speletajaPok-1));
			}
			else if(pretiniekaDarbiba==2) {
				pokemoniArr.get(pretiniekaPok-1).dziedet();
			}
			else if(pretiniekaDarbiba==3) {
				pokemoniArr.get(pretiniekaPok-1).uzbruktIpass(pokemoniArr.get(speletajaPok-1));
			}
			
			}
				
			}while(pokemoniArr.get(speletajaPok-1).getDzivibas()>0 && pokemoniArr.get(pretiniekaPok-1).getDzivibas()>0);
			
			//Nāves paziņojums un pokemona izdzēsāna no arraylist
			if(pokemoniArr.get(speletajaPok-1).getDzivibas()<=0) {
				System.out.println(pokemoniArr.get(speletajaPok-1).getVards()+" nomira!");
				pokemoniArr.remove(speletajaPok-1);
			}else {
				System.out.println(pokemoniArr.get(pretiniekaPok-1).getVards()+" nomira!");
				pokemoniArr.remove(pretiniekaPok-1);
			}
			
			break;
			
			}
			
		}while(izvele!=0);
		
	}

}
