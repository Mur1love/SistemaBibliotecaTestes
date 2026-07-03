public class Livro {

    private String titulo;
    private String autor;
    private String isbn;
    private Boolean disponivel;

    public Livro(){}
    public Livro ( String titulo, String autor, String isbn, Boolean disponivel){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponivel = disponivel;
    }

   public String getAutor(){
    return autor;
   }

   public void setTitulo(String titulo){
    this.titulo = titulo;
   }
  public void setIsbn(String isbn){
    this.isbn = isbn;
  }


}
