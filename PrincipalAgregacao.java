package relacaoClassesAtividades;

public class PrincipalAgregacao {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("Roupa");
		Empresa empresa = new Empresa("Estação Country", departamento);
		
		System.out.println("A impresa é: " + empresa.getNome() + "\nDepartamento: " + departamento.getNome());
	}

}
