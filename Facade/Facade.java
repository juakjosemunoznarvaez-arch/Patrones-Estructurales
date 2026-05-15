package Facade;

class Luces {

    public void encender() {
        System.out.println("Luces encendidas");
    }
}

class TV {

    public void encender() {
        System.out.println("TV encendida");
    }
}

class Sonido {

    public void encender() {
        System.out.println("Sistema de sonido encendido");
    }
}

class CineFacade {

    private Luces luces;
    private TV tv;
    private Sonido sonido;

    public CineFacade() {
        luces = new Luces();
        tv = new TV();
        sonido = new Sonido();
    }

    public void iniciarPelicula() {

        luces.encender();
        tv.encender();
        sonido.encender();

        System.out.println("Película iniciada");
    }
}

public class Facade {

    public static void main(String[] args) {

        CineFacade cine = new CineFacade();

        cine.iniciarPelicula();
    }
}