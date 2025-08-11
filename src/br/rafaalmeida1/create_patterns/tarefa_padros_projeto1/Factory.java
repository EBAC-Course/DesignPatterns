package br.rafaalmeida1.create_patterns.tarefa_padros_projeto1;

public abstract class Factory {

    public Car create(String requestGrade) {
        Car car = retrieveCar(requestGrade);
        car = prepareCar(car);
        return car;
    }

    private Car prepareCar(Car car) {
        car.clean();
        car.mechanicCheck();
        return car;
    }

    abstract Car retrieveCar(String requestGrade);
}