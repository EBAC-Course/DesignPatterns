package br.rafaalmeida1.create_patterns.singleton;

public class SingletonPropriedadeSyncronized {

    private static SingletonPropriedadeSyncronized singleton;
    private String value;

    // E privado porque ninguem consegue instanciar
    private SingletonPropriedadeSyncronized(String value) {
        this.value = value;
    }

    // Thread Safe agora, mas tem que tomar cuidado
    public static synchronized SingletonPropriedadeSyncronized getInstance(String value) {
        if(singleton == null) {
            singleton = new SingletonPropriedadeSyncronized(value);
        }
        return singleton;
    }

    public String getValue() {
        return value;
    }
}
