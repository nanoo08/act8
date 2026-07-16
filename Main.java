package actividadNadia;

public class Main {

    public static void main(String[] args) {

        Guerrero teo = new Guerrero("Teo", 7, 100, 15, "Espada de fuego");
        Guerrero mia = new Guerrero("Mia", 8, 90, 20, "Hacha de guerra");

        System.out.println("=== PERSONAJE 1 ===");
        teo.mostrarInfo();

        System.out.println();

        System.out.println("=== PERSONAJE 2 ===");
        mia.mostrarInfo();

        System.out.println();

        teo.atacar(mia);

        System.out.println();

        System.out.println("=== PERSONAJE 2 DESPUÉS DEL ATAQUE ===");
        mia.mostrarInfo();
        System.out.println("¿Mia sigue viva? " + mia.estaVivo());

        System.out.println();

        System.out.println(">> Teo entrena y sube de nivel!");
        teo.subirNivel();

        System.out.println();

        System.out.println("=== PERSONAJE 1 ACTUALIZADO ===");
        teo.mostrarInfo();
    }
}
