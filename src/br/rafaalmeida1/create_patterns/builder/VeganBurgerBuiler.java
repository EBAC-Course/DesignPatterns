package br.rafaalmeida1.create_patterns.builder;

public class VeganBurgerBuiler extends BurgerBuilder{

    @Override
    void buildBun() {
        burger.setBun("Vegan Whie Bread");
    }

    @Override
    void buildMeat() {
        burger.setMeat("Vegan Beef");
    }

    @Override
    void buildSalad() {
        burger.setSalad("Iceberg");
    }

    @Override
    void buildCheese() {
        burger.setCheese("American Vegan Cheese");
    }

    @Override
    void buildSauce() {
        burger.setSauce("Secret Vegan Sauce");
    }
}
