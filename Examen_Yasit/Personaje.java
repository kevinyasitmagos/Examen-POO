public class Personaje {
   
    Personaje Personaje = new Personaje(){
        private String nombre;
        private int edad;
        private String raza;
        private int nivel;
        static int totalPersonajes;

        public Personaje(String nombre, int edad, String raza, int nivel){
            this.nombre = nombre;
            this.edad = edad;
            this.raza = raza;
            this.nivel = nivel;
            this.totalPersonajes = totalPersonajes;
         //Get
        }
        public static setNombre(String nombre){
            return this.nombre = nombre;
        }
        public static getEdad(int edad){
            return this.edad = edad;
        }
        public static getRaza(String raza){
            return this.raza = raza;
        }
        public static getNivel(int nivel){
            return this.nivel = nivel;
        }
        public static getTotalPersonajes(int totalPersonajes){
            return this.totalPersonajes = totalPersonajes+1;
        }
        //Set
        public void getNombre(String edad){
            this.nombre = nombre;
        }
        public void getEdad(int edad){
            this.edad = edad;
        }
        public void getRaza(String raza){
            this.raza = raza;
        }
        public void getNivel(int nivel){
            this.nivel = nivel;
        }
        public void getTotalPersonajes(int totalPersonajes){
            this.totalPersonajes = totalPersonajes;
        }
        public void MostrarInfo(){
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
            System.out.println("Raza: " + raza);
            System.out.println("Nivel: " + nivel);
        }
        public void Saludar(){
            System.out.println("el personaje " + nombre + "saluda al reino");
        }
        public void SubirNivek(){
            System.out.println("Tu personaje obtuvo un nivel!. El nuevo nivel de tu personaje es " + this.nivel + 1);
        }
        public void Entrenar(){
             System.out.println("Tu personaje obtuvo dos niveles!. El nuevo nivel de tu personaje es " + this.nivel + 2);
        }
    }
}