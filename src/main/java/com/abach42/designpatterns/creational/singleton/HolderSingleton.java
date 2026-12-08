package com.abach42.designpatterns.creational.singleton;

// lazy and thread-safe: the JVM creates INSTANCE when Holder is first loaded
public final class HolderSingleton {

    private HolderSingleton() {
    }

    public static HolderSingleton getInstance() {
        return Holder.INSTANCE;
    }

    private static final class Holder {

        private static final HolderSingleton INSTANCE = new HolderSingleton();
    }
}
