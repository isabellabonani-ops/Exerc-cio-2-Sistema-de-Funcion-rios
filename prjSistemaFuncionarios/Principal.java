package prjSistemaFuncionarios;

public class Principal {
	    public static void main(String[] args) {

	        Gerente gerente = new Gerente("Carlos",101,5000.00,1500.00);

	        Vendedor vendedor = new Vendedor("Ana",102,3000.00,800.00);
	      
	        System.out.println(" GERENTE ");
	        gerente.exibirDados();
	        System.out.println("Salário final: R$ " + gerente.calcularSalario());

	        System.out.println();

	        System.out.println(" VENDEDOR");
	        vendedor.exibirDados();
	        System.out.println("Salário final: R$ " + vendedor.calcularSalario());
	    }
	}

