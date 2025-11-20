public class saiyajin extends heroe {

    void atacar(personaje enemigo) {
        System.out.println(nombre + " usa un Kamehameha TRIPLE!");

        enemigo.vida -= (poder * 3);
        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }

        vida -= 15;
        if (vida < 0) {
            vida = 0;
        }
    }
}