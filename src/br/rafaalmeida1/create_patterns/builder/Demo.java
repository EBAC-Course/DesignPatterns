package br.rafaalmeida1.create_patterns.builder;

public class Demo {

    public static void main(String[] args) {
        // Gerente gerente = new Gerente(new CheeseBurgerBuiler());
        Gerente gerente = new Gerente();
        gerente.setBuilder(new CheeseBurgerBuiler());
        Burger burger = gerente.buildBurger();
        burger.print();

        // Gerente gerente1 = new Gerente(new VeganBurgerBuiler());
        gerente.setBuilder(new VeganBurgerBuiler());
        Burger burger1 = gerente.buildBurger();
        burger1.print();
    }
}
