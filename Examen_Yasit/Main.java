public class Main extends Personaje {
    public static void main(String [] args){
    PedirDatos pedir = new PedirDatos(){
        do { 
        switch (opcion) 
             int opcion = pedir.pedirEntero(1,3);
            System.out.println("1. Crear Mago");
            System.out.println("2. Crear Guerrero");
            System.out.println("3. Mostrar total de personajes");
            case 1:
            String nombre = pedir.pedirCadna("Nombre");
            int edad = pedirEntero("Edad");
            String raza = pedirCadna("Raza");
            int nivel = pedirEntero("Nivel");
            String tipoMagia = pedirCadna("Tipo de Magia");
            int mana = pedirEntero("Mana");
            Mago mago1 = new Mago(nombre, edad, raza, nivel, tipoMagia, mana){
                mago1.mostrarInfo();
                mago1.saludar();
            }
        }
    } while (opcion != 4);
   }
}
