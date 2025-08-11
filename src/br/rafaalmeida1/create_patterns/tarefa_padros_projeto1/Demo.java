package br.rafaalmeida1.create_patterns.tarefa_padros_projeto1;

public class Demo {
    public static void main(String[] args) {
        Customer cliente1 = new Customer("A", true);
        Factory factory1 = getFactory(cliente1);
        Car car1 = factory1.create(cliente1.getGradeRequest());
        car1.startEngine();

        System.out.println();
        System.out.println("---------------------------");
        System.out.println();

        Customer cliente2 = new Customer("B", false);
        Factory factory2 = getFactory(cliente2);
        Car car2 = factory2.create(cliente2.getGradeRequest());
        car2.startEngine();

    }

    private static Factory getFactory(Customer cliente) {
        if(cliente.hasCompanyContract()) {
            return new WithContract();
        } else {
            return new WithoutContract();
        }
    }
}
