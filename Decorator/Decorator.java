package Decorator;

interface Cafe {
    int costo();
}

class CafeSimple implements Cafe {

    @Override
    public int costo() {
        return 5;
    }
}

class LecheDecorator implements Cafe {

    private Cafe cafe;

    public LecheDecorator(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public int costo() {
        return cafe.costo() + 2;
    }
}

class ChocolateDecorator implements Cafe {

    private Cafe cafe;

    public ChocolateDecorator(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public int costo() {
        return cafe.costo() + 3;
    }
}

public class Decorator {

    public static void main(String[] args) {

        Cafe cafe = new CafeSimple();

        cafe = new LecheDecorator(cafe);
        cafe = new ChocolateDecorator(cafe);

        System.out.println("Costo total: " + cafe.costo());
    }
}

