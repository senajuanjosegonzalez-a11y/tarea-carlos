public class personaje {
    
    String nombre;
    int poder;
    int vida;

    void atacar(personaje enemigo) {
        System.out.println(nombre + " ataca!");
        enemigo.vida -= poder;
        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }
    }

    
    void mostrarEstado() {
        System.out.println(nombre + " tiene " + vida + " puntos de vida.");
    }
}