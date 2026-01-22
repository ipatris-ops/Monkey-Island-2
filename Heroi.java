package es.cide.programacion;



public abstract class Heroi extends Personatge implements Speak, Fight {
    //Atributos
    protected String nombreheroi;
    protected int vida=10;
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
    public Heroi(String nombreheroi, int vida, String nom) {
        super(nom, vida);
        this.nombreheroi=nom; //assigno el nombre del heroe a la variable
        this.vida=vida; //assigno la vida del heroe a la variable
       
    }
    
    
    //getters y setters
    public String getNombre() {
        return nombreheroi;
    }
    public int getVida() {
        return vida;
    }


    //metodos
    public void defensar(){         
          
    }
    
    @Override
    public void sayHello() {
        System.out.println("MENSAJE SALUDO");
    }
    @Override
    public void sayGoodBye() {
        System.out.println("MENSAJE DESPEDIDA");
    }
    public boolean vida() {
        return vida>0;
    }
}
