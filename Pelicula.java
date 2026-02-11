public class Pelicula {
    String nombre="nulo";
    String genero="nulo";
    String ano="nulo";
    String director="nulo";
    String duracion="nulo"; 

    public void mostarinfo(){
        System.out.println("La pelicula "+ nombre + "\n del genero "+ genero+ "\n con fecha de salida "+ ano);
        System.out.println("y del director "+ director+" dura "+ duracion);
    }


}