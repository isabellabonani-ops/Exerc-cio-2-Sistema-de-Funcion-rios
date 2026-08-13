package prjSistemaFuncionarios;

public class Vendedor extends Funcionario {
	    private double comissao;

	    public Vendedor(String nome, int matricula, double salario, double comissao) {
	        super(nome, matricula, salario);
	        this.comissao = comissao;
	    }

	    public double getComissao() {
	        return comissao;
	    }

	    public void setComissao(double comissao) {
	        this.comissao = comissao;
	    }

	   
	    public double calcularSalario() {
	        return getSalario() + comissao;
	    }
	}


