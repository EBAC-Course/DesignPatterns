package br.rafaalmeida1.create_patterns.tarefa_padros_projeto1;

public class WithoutContract extends Factory{
    @Override
    Car retrieveCar(String requestGrade) {
        if(requestGrade.equals("A")) {
            return new Ferrari(200, "250 GTO", "red");
        } else {
            return new Lamborghini(100, "Huracan", "yellow");
        }
    }
}
