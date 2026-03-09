package Models;

public class Custo implements FormulaDoGasto {
	private double distancia;
	private double consumoMedio;
	private double precoCombustivel;
	
	public Custo(double distancia, double consumoMedio, double precoCombustivel) {
		this.distancia = distancia;
		this.consumoMedio = consumoMedio;
		this.precoCombustivel = precoCombustivel;
	}

	public double getDistancia() {
		return distancia;
	}

	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}

	public double getConsumoMedio() {
		return consumoMedio;
	}

	public void setConsumoMedio(double consumoMedio) {
		this.consumoMedio = consumoMedio;
	}

	public double getPrecoCombustivel() {
		return precoCombustivel;
	}

	public void setPrecoCombustivel(double precoCombustivel) {
		this.precoCombustivel = precoCombustivel;
	}

	@Override
	public Double FormulaDoCusto() {
		return (distancia/consumoMedio)* precoCombustivel;
	}
	
	
	
	
	
}
