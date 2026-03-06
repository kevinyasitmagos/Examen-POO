public class Guerrero extends Personaje {
    protected String arma;
    protected int fuerza;

    public Guerrero(String nombre, int edad, String raza, int nivel, String arma, int fuerza){
        super(nombre, edad, raza, nivel);
        this.arma = arma;
        this.fuerza = fuerza;
    }
    public void Atacar(){
        System.out.println("El guerrero " + nombre + "ataca con su arma" + arma);
    }
    public void EntrenarFuerza(){
        System.out.println("Aumentar la fuerza en 5, su nueva fuerza es: " + fuerza + 5);
        this.fuerza = (fuerza+5);
    }
    public void mostrarFuerza(){
        System.out.println("La fuerza actual es: " + this.fuerza);
        this.fuerza = (fuerza+20);
    }   
}