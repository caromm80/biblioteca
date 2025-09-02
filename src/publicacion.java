public class publicacion {
    

    protected String titulo;   
    protected String autor;

    public publicacion(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }

    public void mostrarFicha(){
        System.out.println("El título del libro es: " + this.titulo + " y el autor es: " + this.autor);
    }

}
