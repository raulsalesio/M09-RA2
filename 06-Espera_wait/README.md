### 1. Per què s'atura l'execució al cap d'un temps?
L'execució s'atura perquè es produeix una situació de bloqueig (interbloqueig) on tots els fils acaben en estat WAITING. Quan s'ocupen totes les places disponibles (placesDisponibles == 0), els assistents que intenten fer una reserva queden aturats dins del wait(). Com que la mateixa instància d'un assistent pot arribar a reservar més d'una plaça fins a esgotar les 5 places disponibles, arriba un moment en què els 10 fils simultàniament entren a ferReserva() i es queden esperant al wait(). En estar tots els fils bloquejats, cap fil pot arribar a executar cancelaReserva() per cridar al notifyAll() i despertar els altres.

---

### 2. Què passaria si en lloc d'una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? -> Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

- Cas 1:Les places disponibles s'esgoten molt ràpidament i l'execució s'atura al cap de molt pocs segons, ja que la majoria d'accions són reserves i els 10 fils queden bloquejats ràpidament al wait() esperant que s'alliberi alguna plaça.

**Porció de codi modificada (`Assistent.java`):**
```java
if (random.nextFloat() < 0.7f) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

**Sortida resultant:**
```text
Assistent-2 ha fet una reserva. Places disponibles: 4
Assistent-0 ha fet una reserva. Places disponibles: 3
Assistent-5 ha fet una reserva. Places disponibles: 2
Assistent-1 ha fet una reserva. Places disponibles: 1
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 1
Assistent-4 ha fet una reserva. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
```

- Cas 2: Gairebé mai s'arriba a omplir l'aforament (placesDisponibles == 0), per la qual cosa els fils pràcticament mai queden bloquejats al wait() i el programa segueix executant-se indefinidament mostrant majoritàriament intents fallits de cancel·lació perquè els assistents no tenen reserva prèvia.

**Porció de codi modificada (`Assistent.java`):**
```java
if (random.nextFloat() < 0.3f) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

**Sortida resultant:**
```text
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-7 ha fet una reserva. Places disponibles: 4
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-7 ha cancel·lat una reserva. Places disponibles: 5
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 5
```

---

### 3. Per què creus que fa falta la llista i no valdria només amb una variable sencera de reserves?
Fa falta una llista (List<Assistent>) per mantenir un control d'identitat sobre quins assistents tenen realment una reserva activa. Si només es fes servir una variable enter per comptar les places, qualsevol assistent que no hagués fet cap reserva podria executar cancelaReserva(), alliberar una plaça que no li pertanyia i provocar inconsistències (com superar el nombre màxim de places disponibles o cancel·lar reserves d'altres usuaris). Amb la llista es pot comprovar mitjançant assistents.contains(assistent) si aquell fil concret té realment una reserva per cancel·lar.