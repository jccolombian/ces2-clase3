package com.ces2.clase3.models;

@FunctionalInterface
public interface Ver<T,U,V> {

    String ver(T t, U u, V v);
}
