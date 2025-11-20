public class heroe extends personaje {

    void atacar(personaje enemigo) {
        System.out.println(nombre + " lanza un Kamehameha!");
        enemigo.vida -= poder;

        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }
    }
}