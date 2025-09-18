package com.ces2.clase3.repositories;

import com.ces2.clase3.models.Genero;
import com.ces2.clase3.models.Persona;

import java.util.List;

public class Personas {

    public static final List<Persona> personas = List.of(
            new Persona("Andrea", Genero.FEMENINO),
            new Persona("Andres",Genero.MASCULINO),
            new Persona("Andrew",Genero.MASCULINO),
            new Persona("Andreau",Genero.MASCULINO),
            new Persona("Andrade",Genero.FEMENINO),
            new Persona("Andy",Genero.EXTRATERESTRE)
    );

}
