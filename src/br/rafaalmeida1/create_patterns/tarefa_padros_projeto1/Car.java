package br.rafaalmeida1.create_patterns.tarefa_padros_projeto1;

public abstract class Car {

    private int horsePower;
    private String carName;
    private String color;

    public Car(int horsePower, String carName, String color) {
        this.horsePower = horsePower;
        this.carName = carName;
        this.color = color;
    }

    public void startEngine() {
        // System.out.println(getClass().getSimpleName());
        System.out.println("O seu " + carName + " foi inicado com sucesso, e voce esta pronto para usar os " + horsePower + " cavalos");
    }

    public void clean() {
        System.out.println("Carro completamente limpo, e sua cor " + color.toLowerCase() +  " esta brilhante");
    }

    public void mechanicCheck() {
        System.out.println("O carro esta em perfeitas condiçoes!");
    }
}
