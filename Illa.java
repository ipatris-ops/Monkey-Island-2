package es.cide.programacion;

import java.util.Random;

public class Illa {
    //Atributos
    private String nombre; //nombre de la isla
    private int midailla; //Creo las variables
    private String[] piratas = {
        "Guybrush",
        "Herman",
        "Elaine",
        "Carla",
        "Otis",
        "Stan",
        "LeChuck",
    };
    private Random r= new Random(); //Random
    private Pirata[] piratasisla; //creo la variable pirata de cuantos piratas usare en la isla
    private int p; //Numero random del 3-7 para la medida de la isla


    //Constructor

    public Illa(String nombre){ //Creo el constructor de la isla que le va a dar la bienvenida con el nombre de la isla y los piratas que se va a encontrar a lo largo del juego
        this.nombre=nombre;
        p=r.nextInt(3,8);
        piratasisla= new Pirata[p]; //Assigno al pirata cuantos piratas usare en la isla y le doy el valor de p, el numero random obtenido
        
        for (int numeropiratas=0;numeropiratas<p;numeropiratas++) { //Un for para calcular cuantos piratas va a tener la isla
            if (numeropiratas==p-1){
                piratasisla[numeropiratas] = new PirataLeChuck(6, "Pirata LeChuck"); //Asigno a LeChuck siempre la ultima posicion del array de piratas de la isla
                
            }else{
                piratasisla[numeropiratas] = new Pirata(piratas[numeropiratas], r.nextInt(1,4)); //Asigno a los demas piratas un numero random de vidas entre 1-3
            }
                        
        }
        midailla=p; //Asigno la medida de la isla que a salido aleatoriamente en un numero entre 3-7
        System.out.println("Bienvenido a "+nombre+" vas a pelear contra "+midailla+" piratas a lo largo del juego"); //Le doy la bienvenida al juego diciendole como se llama la isla y contra cuantos piratas peleara
    }
    

    //Getters y Setters

    public void setPiratas(int midailla){ 
        this.midailla=midailla; //La medida de la isla es el numero random obtenido del random
    }
    public int getPiratas(){
        return this.midailla; //Devolvemos el valor nuevo de la medida de la isla despues de asignarle el valor random
    }
    public void setnombre(String nombre){ //Creo un setter para darle el nombre de la isla que a dicho el usuario en el main a traves de parametros
        this.nombre=nombre;
    }
    public String getnombre(){ //Creo un getter que devuelve el nombre de la isla
        return this.nombre;
    }
   


    //Metodos
    public Pirata vullUnPirata(int index) {  //Creo el metodo vullUnPirata
        if (index<midailla && index>=0){ //compruebo con un if si ya a pasado por todos los piratas o no, si hay mas sigue jugando sino, le mando un mensaje de que a acabado el juego
            return piratasisla[index];
        }else{
            System.out.println("No hay mas piratas, el juego ha acabado"); //si no hay mas piratas no le devuelvo nada al usuario
            return null;
        }
        
    }
}
