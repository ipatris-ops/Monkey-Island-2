package es.cide.programacion;

import java.util.Random;


public class Pirata extends Personatge implements Speak, Fight {
    
    //Atributos
    //Creo casi todas las variables necesarias para pirata 
    private String nombrepirata;
    private int vidapirata;
    private Random r= new Random();
    private String[] insultospiratas;
    private boolean n=true;
    private static String[] preguntas = {
    "¿Has dejado ya de usar pañales?",
    "¡No hay palabras para describir lo asqueroso que eres!",
    "¡He hablado con simios más educados que tu!",
    "¡Llevarás mi espada como si fueras un pincho moruno!",
    "¡Luchas como un ganadero!",
    "¡Tienes los modales de un mendigo!",
    "¡He oído que eres un soplón despreciable!",
    "¡La gente cae a mis pies al verme llegar!",
    "¡Demasiado bobo para mi nivel de inteligencia!",
    "Obtuve esta cicatriz en una batalla a muerte!"};
    private static String[] respuestas = {
    "¿Por que? ¿Acaso querias pedir uno prestado?",
    "Si que las hay, solo que nunca las has aprendido.",
    "Me alegra que asistieras a tu reunion familiar diaria.",
    "Primero deberias dejar de usarla como un plumero.",
    "Que apropiado, tu peleas como una vaca.",
    "Quería asegurarme de que estuvieras a gusto conmigo.",
    "Qué pena me da que nadie haya oído hablar de ti",
    "¿Incluso antes de que huelan tu aliento?",
    "Estaría acabado si la usases alguna vez.",
    "Espero que ya hayas aprendido a no tocarte la nariz."};
    private int numeroinsultopirata;
    private boolean[] usado={false,false,false};
    private int comprobarnumeroinsultopirata=0;
    private int comprobar=0;
    private int p=0;





    //Constructor
    public Pirata(String nombrepirata, int vida){ //constructor para devolver el nombre del pirata y la vida de el pirata
        super(nombrepirata, vida);
        this.nombrepirata=nombrepirata; //Assigno a la variable el nombre del pirata
        vidapirata=r.nextInt(1,4); //Assigno a la variable la vida del pirata del 1-3
        
        insultospiratas = new String[3]; //Le doy el valor al array de 3 para darle las tres preguntas al pirata dependiendo de su vida
        for (int i=0;i<3;i++){ //Creo un if para assignar los diferentes insultos de el pirata assignado
            int numeropregunta; //VARIABLES
            boolean insultosusados; //VARIABLES
            do { //Creo un do para assignar los diferentes insultos al pirata
                numeropregunta=r.nextInt(preguntas.length); //Le doy un numero random del 0-9 basandome en el array de preguntar
                insultosusados=false; //VARIABLES
                for (int k=0;k<i;k++){ //Creo un for que comprobara que el insulto no se repita
                    if (insultospiratas[k] != null&&insultospiratas[k].equals(preguntas[numeropregunta])) { //Compruebo que la pregunta no este usada, si esta usada le assigno un true para que vuelva a assignar un numero 
                        insultosusados=true; //Explicado en la linea de arriba
                    }
                }
            } while(insultosusados); //Si la respuesta estaba usada vuelve a generar otra y si no la guardamos en el array
            insultospiratas[i]=preguntas[numeropregunta];
            
           
        } 
    }


    //Getters y Setters
    public int getvida(){ //Creo un getter
        return vidapirata; //Devolvemos la vida random del pirata
    }
    public String getNombre() { //Creo un getter 
    return nombrepirata; //Devolvemos el nombre del pirata
    }
    
    public String getInsulto(String insulto){ //Creo un getter para devolver el insulto del pirata
        insulto=insultospiratas[p];
        p++;
        return insulto;
    }





    //Metodos
    @Override
    public void insultar(){ //Creo el metodo insultar del pirata
        
        comprobarnumeroinsultopirata++; //Le sumo uno a la variable cada vez que entra para que cuando llega a 4 el pirata no siga insultando porque tiene como maximo 3 insultos
        if (comprobarnumeroinsultopirata>3) { //Creo un if que he explicado en la linea de arriba
            System.out.println(nombrepirata+ "no tiene mas insultos disponibles");
        }
        do { //Creo un do para que el pirata no diga dos veces el mismo insulto y los diga aleatoriamente independientemente del orden que esten en el array
            numeroinsultopirata=r.nextInt(insultospiratas.length); //Creo el numero random dependiendo de cuantos insultos tenga ese pirata
        } while (usado[numeroinsultopirata]==true); //Si ya esta usado vuelvo a generar un numero random para no dar el mismo insulto
        usado[numeroinsultopirata]=true; //Assigno las posiciones del array usadas a true para no repetir las preguntas dentro de un mismo pirata
        System.out.println(insultospiratas[numeroinsultopirata]); //Devuelvo el insulto del pirata
        String insulto=(insultospiratas[numeroinsultopirata]);
        
    }
    
    @Override
    public void defensar(){ 
    }

    public boolean vida(){ //Creo un metodo para la vida del pirata que devolvera si el pirata esta vivo o no
        vidapirata--;
        return vidapirata>0;
    }
    @Override
    public void sayHello() {
    System.out.println("Hola, inútil"); //mensaje
    }
    @Override
    public void sayGoodBye() {
    System.out.println("Nos volveremos a encontrar"); //mensaje
    }
}