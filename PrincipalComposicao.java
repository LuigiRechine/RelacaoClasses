package relacaoClassesAtividades;

public class PrincipalComposicao {

	public static void main(String[] args) {
		Livro livro = new Livro("Harry Potter e a pedra filosofal", "J. K. Rowling");
		
		System.out.println(livro.getTitulo() + " foi escrito por " + livro.getAutor() + ".");
	}
}