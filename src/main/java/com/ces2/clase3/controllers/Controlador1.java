package com.ces2.clase3.controllers;

import com.ces2.clase3.models.*;
import com.ces2.clase3.repositories.Personas;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.*;
import java.util.stream.Collectors;

@Controller
public class Controlador1 {


    @GetMapping("peticion1")
    public String peticion1(Model model){

        List<Persona> mujeres = Personas.personas.stream()
                .filter(p-> Genero.FEMENINO.equals(p.getGenero()))
                .toList();

        model.addAttribute("datos",mujeres);

        return "vista1";
    }

    public static Predicate<Persona> personPredicate = p -> Genero.FEMENINO.equals(p.getGenero());

    @GetMapping("peticion2")
    public String peticionPredicate(Model model){

        List<Persona> mujeres = Personas.personas.stream()
                .filter(personPredicate)
                .toList();

        model.addAttribute("datos",mujeres);

        return "vista1";
    }

    static int incrementByOne(int number) {
        return number + 1;
    }

    static Function<Integer,Integer> incrementByOneFunction = n -> n + 1;

    static Function<Integer,Integer> multiplyByTen = n -> n * 10;

    Function<Integer,Integer> addBy1AndThenMultiplyBy10 = incrementByOneFunction.andThen(multiplyByTen);

    @GetMapping("peticion3")
    public String peticionFunction(Model model){

        int incremento = incrementByOne(1);

        int incremento2 =  incrementByOneFunction.apply(1);

        int multiplicacion = multiplyByTen.apply(incremento2);

        model.addAttribute("datos",incremento);
        model.addAttribute("datos2",incremento2);
        model.addAttribute("datos3",multiplicacion);
        model.addAttribute("datos4",addBy1AndThenMultiplyBy10.apply(1));
        model.addAttribute("datos5",addBy1AndThenMultiplyBy10.apply(4));


        return "vista2";
    }

    static BiFunction<Integer, Integer, Integer>
            incrementByOneAndMultiplyBiFunction = (n1,n2) -> (n1+1) * n2;

    @GetMapping("peticion4")
    public String peticionBifunction(Model model){

        int result2 = incrementByOneAndMultiplyBiFunction.apply(4,100);

        model.addAttribute("datos",result2);

        return "vista3";
    }

    static Consumer<Cliente> saludarClienteConsumer = Cliente::saludarCliente;

    @GetMapping("peticion5")
    public String peticionConsumer(Model model){

        Cliente maria = new Cliente("Maria","9999999999");
        maria.saludarCliente();

        model.addAttribute("datos",maria.verMensaje());

        Cliente juan = new Cliente("Juan","34566666765");
        saludarClienteConsumer.accept(juan);

        model.addAttribute("datos2",juan.verMensaje());

        return "vista4";
    }

    BiConsumer<Cliente,Boolean> saludarClienteBiConsumer =
            (c,mostrarPhone) ->
                    c.setMensaje(
                            "Hello "+ c.getName() +
                                    ", gracias por registrarse telefono: " +
                                    (mostrarPhone? c.getPhone() : "**********")
                    );

    @GetMapping("peticion6")
    public String peticionBiConsumer(Model model){

        Cliente maria = new Cliente("Maria","9999999999");
        saludarClienteBiConsumer.accept(maria,true);
        model.addAttribute("datos",maria.verMensaje());

        saludarClienteBiConsumer.accept(maria,false);
        model.addAttribute("datos2",maria.verMensaje());

        return "vista5";
    }

    static boolean esTelefonoValido(String number) {

        String[] tresDigitos = {"300","301","302","303","304","305",
                "310","311","312","313","314","320","321","322","323"};

        return Arrays.asList(tresDigitos).contains(number.substring(0, 3)) &&
                number.length() == 10;
    }

    static Predicate<String> esTelefonoValidoPredicate = n ->
    {	String[] tresDigitos = {"300","301","302","303","304","305",
            "310","311","312","313","314","320","321","322","323"};

        return Arrays.asList(tresDigitos).contains(n.substring(0, 3)) &&
                n.length() == 10;
    };


    @GetMapping("peticion7")
    public String peticionPredicate2(Model model){


        model.addAttribute("datos",esTelefonoValido("3104657834"));


        model.addAttribute("datos2",esTelefonoValido("3194657834"));

        model.addAttribute("datos3",esTelefonoValidoPredicate.test("3104657834"));


        model.addAttribute("datos4",esTelefonoValidoPredicate.test("3194657834"));

        return "vista6";
    }

    static Predicate<String> contieneNumero3 = n -> n.contains("3");

    @GetMapping("peticion8")
    public String peticionUsandoVariosPredicate(Model model){


        model.addAttribute("datos",esTelefonoValidoPredicate.and(contieneNumero3).test("3104657834"));


        model.addAttribute("datos2",esTelefonoValidoPredicate.and(contieneNumero3).test("3194657804"));

        model.addAttribute("datos3",esTelefonoValidoPredicate.or(contieneNumero3).test("3104657834"));


        model.addAttribute("datos4",esTelefonoValidoPredicate.or(contieneNumero3).test("3194657804"));

        return "vista7";
    }

    static String getDBConnectionURL() {
        return "jdbc:localhost:5432/users";
    }

    static Supplier<String> getDBConnectionURLSupplier = () ->
            "jdbc:localhost:5432/users";


    @GetMapping("peticion9")
    public String peticionSupplier(Model model){

        model.addAttribute("datos",getDBConnectionURL());
        model.addAttribute("datos2",getDBConnectionURLSupplier.get());

        return "vista8";
    }

    private List<String> resultado = new ArrayList<>();

    @GetMapping("/optionals")
    public String optionals(Model model) {
        resultado.add("OPTIONALS");

        String[]info  = new String[10];

        Object valor = Optional.ofNullable(null).orElseGet(() -> Genero.FEMENINO);

        resultado.add("Optional.ofNullable(null).orElseGet(): "+valor);

        Object valor2 = Optional.ofNullable(Genero.EXTRATERESTRE).orElseGet(() -> Genero.MASCULINO);

        resultado.add("Optional.ofNullable(Genero.EXTRATERESTRE).orElseGet(): "+valor2);

        String defaultStr = "Default Value";

        String result = Optional.empty().orElseGet(() -> defaultStr).toString();
        resultado.add("Result: " + result);

        model.addAttribute("resultado", resultado );
        return "resultado";
    }

    @GetMapping("/excepcion1")
    public String excepcion(Model model) {
        resultado.clear();
        resultado.add("EXCEPTION");

        Object valor3 = Optional.ofNullable(
                null).orElseThrow(
                () -> new IllegalStateException("Exception of Gender...")
        );


        resultado.add("orElseThrow(): "+valor3);


        model.addAttribute("resultado", resultado );
        return "resultado";
    }

    @GetMapping("/excepcion2")
    public String excepcion2(Model model) {
        resultado.clear();
        resultado.add("EXCEPTION");


        Object valor4 = Optional.ofNullable(null).orElseThrow(
                () -> new IllegalStateException("Exception of Gender"));

        resultado.add("orElseThrow(): "+valor4);

        model.addAttribute("resultado", resultado );
        return "resultado";
    }

    @GetMapping("/excepcion3")
    public String excepcion3(Model model) {
        resultado.clear();
        resultado.add("EXCEPTION");

        try {
            Object valor4 = Optional.ofNullable(null).orElseThrow(() -> new IllegalStateException("Exception of Gender"));
        }catch(IllegalStateException ex) {
            resultado.add(" Ocurrio la exception: "+ex);
        }

        model.addAttribute("resultado", resultado );
        return "resultado";
    }

    @GetMapping("/optional2")
    public String optional2(Model model) {
        resultado.clear();
        resultado.add("OPTIONAL");

        Optional.ofNullable(Genero.FEMENINO)
                .ifPresent(value -> resultado.add("ifPresent(): "+value));

        Optional.ofNullable("juan@elpoli.edu.co")
                .ifPresent(value -> resultado.add("Enviando el email a: "+value));

        Optional.ofNullable(null)
                .ifPresent(value -> resultado.add("Enviando el email a: "+value));

        Optional.ofNullable(null)
                .ifPresentOrElse(value -> resultado.add("Enviando el email a: "+value),() -> {
                    resultado.add("No hay email a quien enviar.");
                });



        model.addAttribute("resultado", resultado );
        return "resultado";
    }


    @GetMapping("/peticion10")
    public String patronCombinator(Model model) {
        resultado.clear();
        resultado.add("COMBINATOR");

        Estudiante estudiantevalido = new Estudiante(
                "Alice",
                "alice@gmail.com",
                "+0898787879878",
                LocalDate.of(2000,1,1)
        );

        resultado.add(estudiantevalido.toString());

        boolean validacion1 = EstudianteValidatorService.isValid(estudiantevalido);

        resultado.add("EstudianteValidatorService.isValid(estudiantevalido): "+String.valueOf(validacion1));


        Estudiante estudianteinvalido = new Estudiante(
                "Alice",
                "alicegmail.com",
                "0898787879878",
                LocalDate.of(2000,1,1)
        );


        resultado.add(estudianteinvalido.toString());

        boolean validacion2 = EstudianteValidatorService.isValid(estudianteinvalido);

        resultado.add("EstudianteValidatorService.isValid(estudianteinvalido): "+String.valueOf(validacion2));

        model.addAttribute("resultado", resultado );

        return "resultado";
    }

    @GetMapping("/peticion11")
    public String patronCombinatorFunctional(Model model) {
        resultado.clear();
        resultado.add("COMBINATOR FUNCTIONAL");

        Estudiante estudiantevalido = new Estudiante(
                "Alice",
                "alicegmail.com",
                "0898787879878",
                LocalDate.of(2023,1,1)
        );

        resultado.add(estudiantevalido.toString());

        ValidationResult result = EstudianteRegistrationValidator.isEmailValid()
                .and(EstudianteRegistrationValidator.isPhoneValid())
                .and(EstudianteRegistrationValidator.isAnAdult()).apply(estudiantevalido);

        resultado.add(result.name());

        if(result != ValidationResult.SUCCESS) {
            throw new IllegalStateException(result.name());
        }




        /*

         Estudiante estudiantevalido = new Estudiante(
                "Alice",
                "alice@gmail.com",
                "+0898787879878",
                LocalDate.of(2000,1,1)
        );

        Probarlo en este caso:
Estudiante estudiante = new Estudiante(
						"Alice",
						"alicegmail.com",
						"0898787879878",
						LocalDate.of(2000,1,1)
					);

Y probarlo en este otro caso:
Estudiante estudiante = new Estudiante(
						"Alice",
						"alice@gmail.com",
						"+0898787879878",
						LocalDate.of(2014,1,1)
					);


        * */





        model.addAttribute("resultado", resultado );

        return "resultado";
    }

    static String hello(String nombre, String apellido, Consumer<String> callback){

        String salida = "";

        salida += nombre;

        if(apellido != null){

            salida += " "+apellido;
        } else {

            callback.accept(nombre);
        }

        return salida;

    }

    static String hello2(String nombre, String apellido, Runnable callback){

        String salida = "";

        salida += " "+nombre;

        if(apellido != null){
            salida += " "+apellido;
        } else {
            callback.run();
        }
        return salida;
    }

    @GetMapping("/callbacks")
    public String callbacks(Model model) {

        resultado.add("Ejemplo 1:");

        resultado.add("hello(\"John\",\"Montana\",null)"+hello("John","Montana",null));

        resultado.add("Ejemplo 2:");

        hello("John", null, value -> {
            resultado.add("no apellido proporcionado para " + value);
        });

        resultado.add("Ejemplo usando Runnable:");

        hello2("John", null, () -> {
            resultado.add("no apellido proporcionado");
        });


        model.addAttribute("resultado", resultado );
        return "resultado";
    }



    @GetMapping("/pasarfunciones")
    public String pasarfunciones(Model model) {


        resultado.add("Con un telefono correcto:");

        Cliente sara = new Cliente("Sara","3003475643");

        resultado.add(sara.llamarCliente(esTelefonoValidoPredicate));




        resultado.add("Con un telefono incorrecto:");

        Cliente samuel = new Cliente("Samuel","3063475643");

        resultado.add(samuel.llamarCliente(esTelefonoValidoPredicate));


        model.addAttribute("resultado", resultado );
        return "resultado";
    }



    Ver<Cliente,Boolean,Boolean> verCliente = (c,verNom,verTel) -> {

        return "Cliente "+(verNom? c.getName() : " no se muestra nombre. ") +
                " con telefono: "+(verTel? c.getPhone() : " no se muestra telefono");

    };

    @GetMapping("/definidaPorUsuario")
    public String definidaPorUsuario(Model model) {

        resultado.clear();

        resultado.add("");

        Cliente sara = new Cliente("Sara","3003475643");


        resultado.add("verCliente.ver(sara, true, true): "+verCliente.ver(sara, true, true));
        resultado.add("verCliente.ver(sara, true, false): "+verCliente.ver(sara, true, false));
        resultado.add("verCliente.ver(sara, false, true): "+verCliente.ver(sara, false, true));
        resultado.add("verCliente.ver(sara, false, false): "+verCliente.ver(sara, false, false));

        model.addAttribute("resultado", resultado );
        return "resultado";
    }

}
