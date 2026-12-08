package freimanis;
import java.util.ArrayList;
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
	            + "\n+++++++++++++++++++++"
	            
	        );
	    }
		}
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int izvele;
		ArrayList<Pokemons> pokemoniArr = new ArrayList<>();
		
		do {
			System.out.println("Izvēles\n0-Iziet\n1-Izveidot pokemonu\n2-Apskatīt atribūtus\n3-Cīnīties");
		izvele = scan.nextInt();
		switch(izvele) {
		
		// Izveidot pokemonu
		case 1:
			
			int tipaIzvele;
			
			do {
			System.out.println("Izvēlies pokemona tipu\n0-Atgriezties\n1-Elektriskais\n2-Ūdens");
			tipaIzvele = scan.nextInt();
			
			switch(tipaIzvele) {
			
			case 1:
				Pokemons ePokemons = new ElektriskaisP("Pikachu",150,1);
				pokemoniArr.add(ePokemons);
				break;
			
			case 2:
				Pokemons uPokemons = new UdensP("Squirtle",200,2);
				pokemoniArr.add(uPokemons);
			}
			
			}while(tipaIzvele!=0);
				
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
			
			
			break;
			
			}
			
		}while(izvele!=0);
		
	}

}
