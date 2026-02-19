package platzi.play.contenido;

public class Pelicula {
    public String titulo;
    public String descripcion;
    public int duracion;
    public String genero;
    public int fechaEstreno;
    public double calificacion;
    public boolean disponible;

    //Metodos

    public void reproducir () {
        System.out.println("Estoy reproduciendo " + titulo);
    }

    public String obtenerFichaTecnica (){
        return titulo + " (" + fechaEstreno + ")\n" +
                "Género: " + genero + "\n" +
                "Calificación: " + calificacion + "/5";
    }

    public void calificar (double calificacion) {
        if (calificacion >= 0 && calificacion <=5){
            this.calificacion = calificacion;
        }
    }

    public boolean esPopular () {
        return calificacion >= 4;
    }
}
