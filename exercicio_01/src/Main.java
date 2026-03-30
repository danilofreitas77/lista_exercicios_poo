/*Sistema de Biblioteca (Encapsulamento e Regras de Empréstimo) Você
está desenvolvendo um sistema para uma biblioteca municipal. Crie uma classe Livro
com os atributos privados titulo, autor e disponivel (boolean). Implemente um
construtor que inicialize o livro como disponível. Crie métodos emprestar() e
devolver(). O método emprestar() só deve funcionar se o livro estiver disponível,
alterando o status e exibindo uma mensagem de sucesso. Caso contrário, deve informar
que o livro já está emprestado. Teste na classe Principal.*/

public class Main{

    public static void main(String[] args){
        Livro livro1 = new Livro("Sítio do Pica pau amaralo", "Monteiro Lobato");

        System.out.println(livro1.getTitulo());

        livro1.emprestar();
        livro1.devolver();

    }

}