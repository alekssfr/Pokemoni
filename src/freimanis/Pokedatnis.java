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
	            + "\n+++++++++++++++++++++"
	            
	        );
	    }
		}
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int izvele;
		ArrayList<Pokemons> pokemoniArr = new ArrayList<>();
		Random rand = new Random();
		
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
			int cinasDarbiba;
			int pretiniekaDarbiba;
			
			do {
				
				// Speletaja izvēle
				System.out.println("\nCīņas darbības\n++++++++\n1-Uzbrukt "
				+pokemoniArr.get(pretiniekaPok-1).getVards()+
				"\n2-Dziedēt savu pokemonu\n3-Uzbrukt"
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
