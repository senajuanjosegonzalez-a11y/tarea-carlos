public class main {

    public static void main(String[] args) {

        
        personaje[] luchadores = new personaje[3];

        luchadores[0] = new heroe();
        luchadores[1] = new villano();
        luchadores[2] = new saiyajin(); 

        luchadores[0].nombre = "Goku";
        luchadores[0].poder = 30;
        luchadores[0].vida = 100;

        luchadores[1].nombre = "Freezer";
        luchadores[1].poder = 25;
        luchadores[1].vida = 120;

        luchadores[2].nombre = "Gohan";
        luchadores[2].poder = 35;
        luchadores[2].vida = 110;

        
        for (int i = 0; i < luchadores.length - 1; i++) {
            personaje atacante = luchadores[i];
            personaje enemigo = luchadores[i + 1];

            atacante.atacar(enemigo);
            enemigo.mostrarEstado();
            
        }
    }
}