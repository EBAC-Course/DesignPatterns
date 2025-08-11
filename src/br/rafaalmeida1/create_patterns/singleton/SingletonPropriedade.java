package br.rafaalmeida1.create_patterns.singleton;

public class SingletonPropriedade {

    private static SingletonPropriedade singleton;
    private String value;

    // E privado porque ninguem consegue instanciar
    private SingletonPropriedade(String value) {
        this.value = value;
    }

    public static SingletonPropriedade getInstance(String value) {
        if(singleton == null) {
            singleton = new SingletonPropriedade(value);
        }
        return singleton;
    }

    public String getValue() {
        return value;
    }
}
