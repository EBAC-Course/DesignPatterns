package br.rafaalmeida1.create_patterns.singleton;

public class DemoSingletonPropriedade {

    public static void main(String[] args) {
        SingletonPropriedade singleton = SingletonPropriedade.getInstance("teste");
        SingletonPropriedade singleton2 = SingletonPropriedade.getInstance("teste1");

        System.out.println(singleton.getValue());
        System.out.println(singleton2.getValue());
    }
}
