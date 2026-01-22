package es.cide.programacion;

//HEROI
public class Elaine extends Heroi {
    

    //Atributos
    //Creo las diferentes variables de elaine
    String[] respuestas = {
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
    //Constructor

    public Elaine(String nombreheroi,int vida){ //Creo un constructor para devolver al usuario su nombre y los puntos de vida que va a tener para todo el juego (bienvenida parte2)
        super("Elaine Marley", 10, "Elaine");
        
        System.out.println("Bienvenida Elaine"+" tienes "+vida+" puntos de vida" ); //Se lo devuelvo al usuario
    }
    //Getters y Setters
    public int getVida(){ //Creo un getter que devuelve la vida que tiene el usuario
        return vida;
    }
    public String getNombre(){
        return nombreheroi;
    }


    //Metodos
    public void insultar(){

    }
    
    public void defensar(){ //Creo el metodo defensa donde el usuario responde al insulto del pirata
        System.out.println("Aqui tienes la lista de respuestas, elige la correcta (0,1,2,3...)");
        for (int q=0;q<10;q++){ //Creo un for para enseñarle al usuario todas las respuestas
            System.out.println(respuestas[q]);
        
    }
    
    }
    @Override
    public void sayHello() {
        System.out.println("Hola, sóc l'Elaine Marley, governadora de Melee Island"); //mensaje
    }
    @Override
    public void sayGoodBye() {
        System.out.println("Ha estat un plaer. Fins una altra ocasió"); //mensaje
    }

    public boolean vida() { 
        vida--; 
        return vida>0;
    }
}
