package es.cide.programacion;

import java.util.Random;


public class Guybrush extends Heroi {
    //Atributos
    private String[] respuestas = {
    "0)¿Por que? ¿Acaso querias pedir uno prestado?",
    "1)Si que las hay, solo que nunca las has aprendido.",
    "2)Me alegra que asistieras a tu reunion familiar diaria.",
    "3)Primero deberias dejar de usarla como un plumero.",
    "4)Que apropiado, tu peleas como una vaca.",
    "5)Quería asegurarme de que estuvieras a gusto conmigo.",
    "6)Qué pena me da que nadie haya oído hablar de ti",
    "7)¿Incluso antes de que huelan tu aliento?",
    "8)Estaría acabado si la usases alguna vez.",
    "9)Espero que ya hayas aprendido a no tocarte la nariz."};
    private Random r = new Random();
    private String[] respuestas2 = new String[4];
    private int respuestaCorrecta;
    private int numero;
    private int n=0;
    //Constructor
    public Guybrush(String nombreheroi, int vida) {
        super("GuyBrush Threepwood", 10, "Guybrush");
        System.out.println("Bienvenido "+ nombreheroi+","+" tienes "+vida+" puntos de vida" ); //Se lo devuelvo al usuario
    }
    




    //getters y setters
    public String getNombre() {
        return nombreheroi;
    }
    public int getVida() {
        return vida;
    }



    //metodos
    public void insultar(){
        
    }
    @Override
    public void defensar(){ //Creo el metodo defensa donde el usuario responde al insulto del pirata
        System.out.println("Aqui tienes la lista de respuestas, elige la correcta (0,1,2,3...)");
        for (n=0;n<4;n++){ 
            numero=0;
            boolean repetido=false;
            respuestas2[n]=respuestas[numero];
            

            do { //le digo al usuario las respuestas de cada ronda sin que se repitan
                numero=r.nextInt(0,10);
                repetido=false;
                for (int m=0;m<n;m++){
                    if (respuestas2[m].equals(respuestas[numero])){
                        repetido=true;
                    }
                }
            } while (repetido);
            respuestas2[n]=respuestas[numero];
            respuestas[n]=respuestas[numero];
        }


        for (int q=0;q<4;q++){ //Creo un for para enseñarle la mitad de respuestas al usuario
            System.out.println(respuestas[q]);
        }
       

    }
    

    @Override
    public void sayHello() {
        System.out.println("Sóc en Guybrush Threepwood, aspirant a pirata"); //mensaje
    }
    @Override
    public void sayGoodBye() {
        System.out.println("Me'n vaig però tornaré!"); //mensaje
    }

    public boolean vida() { //guybrush pierde dos de vida porque no tiene recursos
        vida=vida-2;
        return vida>0;
    }
}