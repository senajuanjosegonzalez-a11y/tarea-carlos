public class villano extends personaje {

    void atacar(personaje enemigo) {
        System.out.println(nombre + " lanza un ataque oscuro!");
        enemigo.vida -= poder;

        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }
    }
}