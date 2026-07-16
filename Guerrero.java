package actividadNadia;

public class Guerrero extends Personaje {

    private String arma;

    public Guerrero(String nombre, int nivel, int hp, int ataque, String arma) {
        super(nombre, nivel, hp, ataque);
        this.arma = arma;
    }

    public void atacar(Personaje enemigo) {
        System.out.println(">> " + nombre + " ataca a " + enemigo.nombre + " con su " + arma + "!");
        enemigo.recibirDanio(getAtaque());
        System.out.println(">> " + enemigo.nombre + " recibió " + getAtaque() + " de daño.");
    }

     public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Arma: " + arma);
    }
}