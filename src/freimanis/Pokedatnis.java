package freimanis;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Image;

public class Pokedatnis {
	
	static final String FAILS = "pokemoni.dat";
	
	// Metode pokemoniArr saglabāšanai
	public static void saglabat(ArrayList<Pokemons> pokemoniArr) {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FAILS))) {
			out.writeObject(pokemoniArr);
			System.out.println("Saglabāts!");
		} catch (IOException e) {
			System.out.println("Neizdevās saglabāt: " + e.getMessage());
		}
	}
	
	//Metode pokemoniArr nolasīšanai
	@SuppressWarnings("unchecked")
	public static ArrayList<Pokemons> nolasit() {
		File fails = new File(FAILS);
		if (!fails.exists()) {
			return new ArrayList<>();
		}
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fails))) {
			return (ArrayList<Pokemons>) in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			System.out.println("Neizdevās nolasīt: " + e.getMessage());
			return new ArrayList<>();
		}
	}
	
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
		String izvele;
		ArrayList<Pokemons> pokemoniArr = nolasit();
		String visiPokemoni[][] = {
				{"Pikachu", "Elektrisks"}, {"Raichu", "Elektrisks"}, {"Squirtle", "Ūdens"}, {"Vaporeon", "Ūdens"}
				};
		Random rand = new Random();
		
		ImageIcon logoOrig = new ImageIcon(Pokedatnis.class.getResource("/Bildes/logo.png"));
		Image logoIzmers = logoOrig.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
		ImageIcon logo = new ImageIcon(logoIzmers);
		
		
		do {
			System.out.println("Izvēles\n0-Iziet\n1-Izveidot pokemonu\n2-Apskatīt atribūtus\n3-Cīnīties\n4-Dzēst pokemonu");
			
		String[] izveles = {"Iziet", "Izveidot pokemonu", "Apskatīt atribūtus", "Cīnīties", "Dzēst pokemonu"};
		
		izvele =  (String) JOptionPane.showInputDialog(null, "Izvēlies darbību", "Darbības",  JOptionPane.QUESTION_MESSAGE, logo, izveles, izveles[0]);
		
		if(izvele==null) {
			break;
		}
		
		switch(izvele) {
		
		// Izveidot pokemonu
		case "Izveidot pokemonu":

		    String[] pokemonuIzveles = new String[visiPokemoni.length];
		    for (int i = 0; i < visiPokemoni.length; i++) {
		        pokemonuIzveles[i] = visiPokemoni[i][0] + " (" + visiPokemoni[i][1] + ")";
		    }

		    while (true) {
		        String izvelets = (String) JOptionPane.showInputDialog(
		            null, "Izvēlies pokemonu", "Izveidot pokemonu",
		            JOptionPane.QUESTION_MESSAGE, logo,
		            pokemonuIzveles, pokemonuIzveles[0]);

		        if (izvelets == null) {
		            break;
		        }

		        int indekss = -1;
		        for (int i = 0; i < pokemonuIzveles.length; i++) {
		            if (pokemonuIzveles[i].equals(izvelets)) {
		                indekss = i;
		                break;
		            }
		        }

		        String vards = visiPokemoni[indekss][0];
		        String tips = visiPokemoni[indekss][1];

		        switch (tips) {
		            case "Elektrisks":
		                pokemoniArr.add(new ElektriskaisP(vards, 150, 1));
		                break;
		            case "Ūdens":
		                pokemoniArr.add(new UdensP(vards, 200, 1));
		                break;
		        }

		        saglabat(pokemoniArr);
		        JOptionPane.showMessageDialog(null, vards + " izveidots!",
		            "Izveidots", JOptionPane.INFORMATION_MESSAGE, logo);
		    }
		    break;
		
		// Apskatit pokemonu	
		case "Apskatīt atribūtus":
			pokemonuSaraksts(pokemoniArr);
			break;
		
		// Cīnīties
		case "Cīnīties":
			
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
			saglabat(pokemoniArr);
			break;
			
			//Dzēst pokemonu
		case "Dzēst pokemonu":
			
			if(pokemoniArr.isEmpty()) {
				System.out.println("Nav pokemonu");
				break;
			}
			
			int dzestPok;
			
			do {
				pokemonuSaraksts(pokemoniArr);
				System.out.println("0-Iziet\nIzvēlies pokemonu kuru dzēst (skaitlis):");
				dzestPok = scan.nextInt();
				
				if(dzestPok!=0) {
				pokemoniArr.remove(dzestPok-1);
				}
				
			}while(dzestPok!=0);
			break;

			}
		
			
		}while(izvele!="Iziet");
		saglabat(pokemoniArr);
		
	}

}
