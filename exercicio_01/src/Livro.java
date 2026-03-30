public class Livro {

    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public void emprestar(){
       if (disponivel){
           disponivel = false;
           System.out.println("Livro " + titulo + " recebido!");
       }
    }

    public void devolver(){
        if(!disponivel){
            disponivel = true;
            System.out.println("Livro " + titulo + " devolvido!");
        }
    }


    public String getTitulo(){
        return titulo;
    }

}
