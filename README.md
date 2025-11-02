# Proiectarea Algoritmilor - Tema 2

## Problema 1 - Numarare

### Descrierea problemei:

Se dau doua grafuri orientate aciclice, fiecare cu câte N noduri si M
muchii. Vi se cere sa determinati numarul de lanturi elementare de la 1 la N comune
în ambele grafuri, modulo 10^9 + 7.


### Rezolvare:

Pentru a rezolva aceasta problema, am avut nevoie mai intai sa identific muchiile
comune pentru cele 2 grafuri. Am folosit un set pentru a retine muchiile primului
graf iar mai apoi la citirea muchiilor celui de-al doilea graf, am verificat daca
acestea se regasesc in setul de muchii al primului graf. Daca da, am utilizat
muchia pentru constructia grafului comun.

Pentru a determina numarul de lanturi elementare de la 1 la N, mai intai am
sortat nodurile in ordinea topologica. Am folosit un vector de intregi pentru a
retine numarul de dependente ale fiecarui nod. Am adaugat nodurile fara dependente
intr-o coada si am inceput Sortarea Topologica. Atata timp cat coada nu este goala,
am eliminat nodul curent din coada si am decrementat numarul de dependente ale
fiecărui nod adiacent. Daca numarul de dependente al nodului adiacent devine 0,
acesta este adaugat in coada. La final voi obtine vectorul de noduri sortat.

Pentru a determina numarul de lanturi elementare de la 1 la N, m-am folosit de
conceptul de programare dinamica. Am folosit un vector de intregi pentru a retine
numarul de lanturi elementare de la 1 la nodul curent. La inceput, numarul de
lanturi elementare de la 1 la nodul 1 este 1. Pentru fiecare nod dintre cele
sortate, am actualizat nuumarul de lanturi elementare pentru vecinii sai. La final,
pe pozitia N voi avea numarul de lanturi elementare de la 1 la N.

### Complexitate:

- Complexitatea algoritmului este O(N + M), unde N este numarul de noduri si M
  numarul de muchii.



## Problema 2 - Trenuri

### Descrierea problemei:

Se dau 2 orase, orasul de plecare si orasul de sosire si M trasee directe intre
doua orase. Se cere numarul maxim de orase care pot fi vizitate.


### Rezolvare:

Pntru rezolvarea acestei probleme, ca si pentru problema anterioara am sortat
nodurile in ordinea topologica. Aceasta sortare imi va permite sa parcurg
graful in ordinea corecta, astfel incat ficare nod sa fie vizitat inainte de a
fi vizitatii nodurile adiacente.

Dupa obtinerea sortarii nodurilor, am utilizat conceptul de programare dinamica
pentru a determina numarul maxim de orase care pot fi vizitate de la orasul de
start pana la orasul de sosire. Am folosit un Dictionar pentru a retine numarul
maxim de orase care pot fi vizitate de la orasul de start pana la fiecare nod.
La inceput, numarul maxim de orase care pot fi vizitate de la orasul de start
este 1. Pentru fiecare nod adiacent am actualizat numarul de orase vizitate.
Rezultatul se gaseste pe pozitia orasului de sosire.

### Complexitate:

- Complexitatea algoritmului este O(N + M), unde N este numarul de noduri si M
  numarul de muchii.


## Problema 3 - Drumuri

### Descrierea problemei:

Se da un graf orientat cu costuri pe muchii si 3 noduri x, y, z. Se cere sa se
gaseasca o submultime de muchii a caror suma este minima astfel încât sa existe cel
putin un drum care pleaca din nodul x si cel putin un drum care pleaca din nodul y,
ambele ajungând în nodul z.


### Rezolvare:

Am folosit algoritmul lui Dijkstra pentru a determina cel mai scurt drum de la
x pana la toate nodurile din graf. Am facut acelasi lucru si pentru y. Pentru z
am folosit algoritmul lui Dijkstra doar ca pe graful inversat, pentru ca nu
cunosc punctul de start, dar stiu punctul de final.

Dupa ce am obtinut distantele minime de la x, y si z la toate nodurile din graf
am parcurs cei 3 vectori de distante si am actualizat suma minima a drumurilor.

- Algorithmul lui Dijkstra:

Am utilizat un vector de longuri ce reprezinta vectorul de distante pe care initial
l-am initializat cu valoarea infinit, iar distanta de la nodul de start la el insusi
cu 0. Am folosit un PriorityQueue pentru a retine muchiile in functie de costul lor.
Am adaugat nodul de start in coada, iar atata timp cat coada nu este goala, am
scos nodul curent din coada si am actualizat distantele vecinilor sai cu cea mai
mica distanta gasita pana in acel moment.

### Complexitate:

- Complexitatea algoritmului este O((N + M) log N), unde N este numarul de noduri si M
  numarul de muchii. (in special este data de algoritmul lui Dijkstra, care foloseste
o coada de prioritati)




