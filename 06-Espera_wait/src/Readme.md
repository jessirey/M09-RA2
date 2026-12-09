

Preguntes

1.Per què s'atura l'execució al cap d'un temps?

Les places disponibles es reserven i cancel·len a la mateixa probabilitat 50%. Per això, arriba un punt que tots els assistents ja han executat una reserva, i esperat fins que una quedi lliure fins a quedar-se sense places disponibles.


2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probailitats? -> Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

```java

//Variable a nivel de clase para modificar su probabilidad
private static final int PROBABILIDAD = // aqui se pone 70 o 30 dependiendo el caso;


        if(rand.nextInt(100) < PROBABILIDAD) {
            esdeveniment.ferReserva(this);
        } else {
            esdeveniment.cancelaReserva(this);
        }
        Thread.sleep(rand.nextInt(1000));
````

En cas que el 70% sigui de fer reserva i el 30% de cancel·lar-la. El temps d'execució serà menor perquè s'ocuparan més ràpidament les places disponibles i es cancel·laran menys les reserves.

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-5 ha fet una reserva. Places disponibles: 3
Assistent-6 ha fet una reserva. Places disponibles: 2
Assistent-1 ha fet una reserva. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lar una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-3 ha cancel·lar una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0

````
Si és 30% de reserva i el 70% de cancel·lar. Es demora més temps a completar la seva execució perquè hi ha més places disponibles i més cancel·lacions, per tant, sempre hi haurà almenys una plaça disponible.

```
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-5 ha fet una reserva. Places disponibles: 3
Assistent-6 ha fet una reserva. Places disponibles: 2
Assistent-1 ha fet una reserva. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lar una reserva. Places disponibles: 1
Assistent-3 ha fet una reserva. Places disponibles: 0
Assistent-3 ha cancel·lar una reserva. Places disponibles: 1
Assistent-2 ha fet una reserva. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0


```
3. Perqué creus que fa falta la llista i no valdria només amb una variable sencera de reserves?


Perquè cal tractar cada element de la llista com un fil independent, perquè mentre s'executi una, l'altra espereu i es desenvolupi aquest flux d'execució, alhora de notificar als altres elements de la llista i no tot les reserves en una sola variable d'assistent, perquè no es podrà desenvolupar aquest flux de treball amb una variable sencera de reserves.