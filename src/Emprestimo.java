import java.time.LocalDate;

public class Emprestimo {
   private  Livro livro ;
   private Usuario usuario;
   private LocalDate dataEmprestimo;

   public Emprestimo(Livro livro, Usuario usuario,  LocalDate dataEmprestimo){
    this.livro = livro;
    this.usuario = usuario;
    this.dataEmprestimo = dataEmprestimo;
   }
    public  Emprestimo(){
        
    }

} 

