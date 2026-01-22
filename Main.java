package es.cide.programacion;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    //Variables para el main
    String[] preguntas = {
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
    int respuestaCorrectaInsulto =0;
    Scanner sc= new Scanner(System.in);
    String nombre;
    String nombreheroi;
    String insulto="";
    String respuestaheroi;
    boolean pelea=true;
    boolean vidapirata=true;
    boolean n=true;
    //Fin variables

    System.out.println("Que nombre le quieres poner a la isla?"); //le pido el nombre de la isla
    nombre=sc.nextLine(); //nombre de la isla 
    Illa isla = new Illa(nombre); //constructor de illa
    System.out.println("Que heroe quieres seleccionar? Elaine (es la primera vegada que s'enfronta als pirates, per tant tendrá totes les possibles respostes.) o Guybrush ( ja es un pirata experimentat només l'hi surten sempre la meitat de les possibles respostes, però no sempre contindrá la correcte (es aleatori)"); //le pido el nombre del heroe
    nombreheroi=sc.nextLine(); //nombre del heroe
    Heroi heroi;
    if (nombreheroi.equals("Elaine")) {
        heroi = new Elaine(nombreheroi,10); //contructor de heroe
    }else if(nombreheroi.equals("Guybrush")){
        heroi = new Guybrush(nombreheroi,10); //contructor de heroe
    }else{
        heroi = new Elaine(nombreheroi, 10);
    }
    heroi.sayHello();

        for (int i=0; i<isla.getPiratas(); i++){ //bucle for para comprobar que no se repita mas del numero de rondas de la isla que a salido con el random
            pelea=true; //assigno pelea a true para que se vuelva a poder pelear contra otro pirata
            Pirata pirataActual =isla.vullUnPirata(i); //constructor de pirata con un indice en este caso la variable iniciada en el for anterior
            if (pirataActual==null){ //si el metodo vullUnPirata(i) no devuelve pirata no ejecuto nada
                i=isla.getPiratas(); //assigno el valor de la medida de la isla a i para salir del for
            }
            pirataActual.sayHello();
            System.out.println("Te enfrentas a "+ pirataActual.getNombre()); //le digo al usuario el nombre del pirata con el que pelea en ese momento
            System.out.println("Tiene "+ pirataActual.getvida()+ " vidas"); //le digo las vidas del pirata
            while (pelea){ //creo un while para la pelea entre el heroe y el pirata
                insulto=pirataActual.getInsulto(insulto); //assigno el insulto del pirata
                System.out.println("El pirata te insulta diciendote: ");
                System.out.println(insulto); //le digo el insulto al heroe en caso de que tenga insultos si no le digo que no hay mas disponibles
                if (insulto.equals("Tu madre era un pez de agua dulce")) {
                    respuestaCorrectaInsulto=8;
                }
                if (insulto.contains("no tiene mas insultos disponibles") && vidapirata){ //creo un if por si no tiene mas insultos el pirata y en ese caso salgo del while assignando pelea a false
                    pelea=false; //explicado en la linea de arriba
                    vidapirata=false;   
                    continue; //uso un continue para que el usuario no de respuestas cuando el pirata no tiene insultos
                }
            for(int r=0;r<10;r++){ //assigno la respuesta correcta
                if(preguntas[r].equals(insulto)){
                    respuestaCorrectaInsulto=r;
                    r=11;
                }
            }
            n=true; //permito que el bucle de respuestas funcione cada ronda
            while (n) {
                heroi.defensar(); //leo la respuesta del heroe
            System.out.println("Elige tu respuesta 0,1,2,3");
            int respuestaUsuario=sc.nextInt();
            if (respuestaUsuario>=0 && respuestaUsuario<=9) {
                n=false; //si la respuesta es valida compruebo que sea correcta o no
                if (respuestaUsuario==respuestaCorrectaInsulto) {
                    System.out.println("Respuesta correcta, el pirata pierde vida");
                    pirataActual.vida();
                    if (pirataActual.getvida()<=0) {
                        System.out.println("Has derrotado al pirata");
                        pelea=false;
                        pirataActual.sayGoodBye(); //cierro el bucle y mando el mensaje de despedida
                    }
                }else{
                    System.out.println("Respuesta incorrecta, pierdes vida");
                    heroi.vida();
                    if (heroi.getVida()<=0) {
                        System.out.println("Has perdido todas tus vidas");
                        pelea=false;
                        i=isla.getPiratas(); //cierro los dos bucles y mando el mensaje de despedida
                        heroi.sayGoodBye();
                    }
                }
            }else{
                System.out.println("Respuesta invalida di un numero del 0-9"); //le digo que es invalida y que vuelva a escribir la respuesta
                
            }
            }
            
                

        }
        
    }
    if (heroi.getVida()>0){ // al salir del bucle for compruebo si el usuario a ganado el juego o no, si a ganado, tiene mas de 0 vidas le doy un mensaje de enhorabuena
            System.out.println("Has ganado el juego "+ heroi.getNombre()); //mensaje
            System.out.println("Enhorabuena heroe!"); //mensaje
            heroi.sayGoodBye(); //mensaje
        }

sc.close(); //cierro el scanner
} 
}