package freimanis;
import java.util.ArrayList;
import java.util.Scanner;

public class Pokedatnis {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int izvele, tipaIzvele;
		ArrayList<Pokemons> pokemoniArr = new ArrayList<>();
		
		do {
			System.out.println("Izvēles\n0-Iziet\n1-Izveidot pokemonu\n2-Apskatīt atribūtus");
		izvele = scan.nextInt();
		switch(izvele) {
		
		// Izveidot pokemonu
		case 1:
			
			do {
			System.out.println("Izvēlies pokemona tipu\n0-Atgriezties\n1-Elektriskais\n2-Ūdens");
			tipaIzvele = scan.nextInt();
			
			switch(tipaIzvele) {
			
			case 1:
				ElektriskaisP ePokemons = new ElektriskaisP("Pikachu",150,1);
				pokemoniArr.add(ePokemons);
				break;
			
			case 2:
				UdensP uPokemons = new UdensP("Squirtle",200,2);
				pokemoniArr.add(uPokemons);
			}
			
			}while(tipaIzvele!=0);
				
			break;
		
		// Apskatit pokemonu	
		case 2:
			if(pokemoniArr.size()==0) {
				System.out.println("Nav pokemonu");
				break;
			}
			System.out.println("Pokemonu saraksts\n");
			for(int i=0; i<pokemoniArr.size(); i++) {
				System.out.println("Vārds: "+pokemoniArr.get(i).getVards()+"\nDzīvības: "+pokemoniArr.get(i).getDzivibas()+"\nLīmenis: "+pokemoniArr.get(i).getLimenis()+"\n+++++++++++++++++++++");
			}
			
			break;
			
		}
		
		}while(izvele!=0);
		
	}

}
