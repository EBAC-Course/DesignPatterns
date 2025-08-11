package br.rafaalmeida1.create_patterns.singleton;

public class Singleton {

    private static Singleton singleton;

    // E privado porque ninguem consegue instanciar
    private Singleton() {

    }

    public static Singleton getInstance() {
        if(singleton == null) {
            singleton = new Singleton();
        }
        return singleton;
    }
}
