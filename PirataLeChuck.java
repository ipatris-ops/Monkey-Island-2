package es.cide.programacion;
import java.util.Random;
import java.util.Scanner;

public class PirataLeChuck extends Pirata{ 
    //atributos
    private String nombrepirata="LeChuck";
    private int vida; //LA VIDA ES X2
    private String[] insultos= {
        "",
        "",
        "",
        "",
    };
    private Random r=new Random();
    private Scanner sc=new Scanner(System.in);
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
    private String[] insultospiratas;
    private int comprobarnumeroinsultopirata=0;
    private int numeroinsultopirata;
    private boolean[] usado={false,false,false};
    private int p=0;
    

    //constructor
    public PirataLeChuck(int vida, String nombrepirata) {
        super(nombrepirata, vida); //Le doy el doble de vida que a los demas piratas
        this.insultos= new String[4]; //Le doy el valor al array de 4 para darle las cuatro preguntas a LeChuck
        this.vida=vida*2;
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
            this.insultos[i]=insultospiratas[i];
        }
        this.insultos[3]="Tu madre era un pez de agua dulce"; //Assigno el ultimo insulto de LeChuck
    }

    //getters y setters
    public String getNombrepirata() {
        return nombrepirata;
    }
    public String getInsulto(String Insulto){
        String insulto=insultos[p];
        p++;
        return insulto;
    }

    //metodos
    @Override
    public void insultar() {
        comprobarnumeroinsultopirata++; //Le sumo uno a la variable cada vez que entra para que cuando llega a 4 el pirata no siga insultando porque tiene como maximo 3 insultos
        if (comprobarnumeroinsultopirata>3) { //Creo un if que he explicado en la linea de arriba
            System.out.println(nombrepirata+ " tiene un ultimo insulto disponible");
        }
        do { //Creo un do para que el pirata no diga dos veces el mismo insulto y los diga aleatoriamente independientemente del orden que esten en el array
            numeroinsultopirata=r.nextInt(insultospiratas.length); //Creo el numero random dependiendo de cuantos insultos tenga ese pirata
        } while (usado[numeroinsultopirata]==true); //Si ya esta usado vuelvo a generar un numero random para no dar el mismo insulto
        usado[numeroinsultopirata]=true; //Assigno las posiciones del array usadas a true para no repetir las preguntas dentro de un mismo pirata
        System.out.println(insultos[numeroinsultopirata]); //Devuelvo el insulto del pirata
    }
    
    @Override
    public void  defensar(){
    }
    public boolean vida() {
        vida--;
        return vida>0;
    }
    @Override
    public void sayHello() {
        System.out.println("Hola, inútil"); //mensaje
    }
    @Override
    public void sayGoodBye() {
        System.out.println("Ningún mortal escapará de mi ira"); //mensaje
    }

}