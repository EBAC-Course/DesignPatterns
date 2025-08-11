package br.rafaalmeida1.create_patterns.tarefa_padros_projeto1;

public class WithContract extends Factory{
    @Override
    Car retrieveCar(String requestGrade) {
        if(requestGrade.equals("A")) {
            return new Volks(20300, "Fuscao", "PRETO");
        } else {
            return new Fiat(312032, "Uno Mille ( com escada )", "white");
        }
    }
}
