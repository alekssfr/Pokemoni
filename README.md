# Pokemoni
Vienkārša konsoles spēle Java valodā, kurā var izveidot Pokemonus un likt tiem cīnīties.

## Programmas Funkcijas
- Izveidot pokemonus
- Apskatīt visu pokemonu atribūtus (vārds, dzīvības, līmenis, tips)
- Likt diviem pokemoniem cīnīties
- Automātiski saglabāt pokemonus failā, lai tie nepazūd, aizverot programmu

## Cīņas
Cīņai vajag vismaz 2 pokemonus. Izvēlies savu pokemonu un pretinieku. Katrā gājienā vari:

1. Uzbrukt: parasts uzbrukums
2. Dziedēt: atjauno nedaudz dzīvību
3. Īpašais uzbrukums: katram tipam savs

## Projekta Struktūra

Klase         | Apraksts
------------- | -------------
Pokedatnis.java  | 	Galvenā klase ar izvēlni, saglabāšanu un cīņas loģiku
Pokemons.java  | Abstrakta virsklase ar pamata pokemona atribūtiem un metodēm
ElektriskaisP.java | Apakšklase elektriskā tipa pokemoniem
UdensP.java | Apakšklase ūdens tipa pokemoniem
