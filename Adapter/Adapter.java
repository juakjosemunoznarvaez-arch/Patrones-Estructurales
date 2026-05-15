package Adapter;

class MotorEuropeo {

    public String conectarEuropeo() {
        return "Motor europeo conectado";
    }
}

class Adaptador {

    private MotorEuropeo motor;

    public Adaptador(MotorEuropeo motor) {
        this.motor = motor;
    }

    public String conectar() {
        return motor.conectarEuropeo();
    }
}

public class Adapter {

    public static void main(String[] args) {

        MotorEuropeo motor = new MotorEuropeo();

        Adaptador adaptador = new Adaptador(motor);

        System.out.println(adaptador.conectar());
    }
}