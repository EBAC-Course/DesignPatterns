package br.rafaalmeida1.create_patterns.factory;

public class SemContratosFactory extends Factory{
    @Override
    Car retrieveCar(String requestedGrade) {
        if("A".equals(requestedGrade)) {
            return new BrasiliaCar(300, "cheio", "amarela");
        } else {
            return null;
        }
    }
}
