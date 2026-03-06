public class Mago extends Personaje {
protected String tipoMagia;
protected int mana;

public Mago(String nombre, int edad, String raza, int nivel, String tipoMagia, int mana){
super(nombre, edad, raza, nivel);
this.tipoMagia = tipoMagia;
this.mana = mana;
}
public void LanzarHechizo(){
    System.out.println("El mago " + nombre + "laza un hechizo de " + tipoMagia + (mana - 10));
    this.mana = (mana - 10);
}
public void mostrarMana(){
    System.out.println("El mana actual es " + this.mana);
}
public void recargarMana(){
    System.out.println("El mana aumentó:" + (mana + 20));
    this.mana = (mana + 20);
}
}