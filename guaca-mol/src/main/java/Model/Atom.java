package Model;
public class Atom {
	private final String name;
	private final double molarMass;
	private final String symbol;
	
	public Atom (String name, double molarMass, String symbol) {
		this.name=name;
		this.molarMass=molarMass;
		this.symbol=symbol;
	}
	
	//Fluent notation for getters
	public String name() {
		return this.name;
	}
	public double molarMass() {
		return this.molarMass;
	}
	public String symbol() {
		return this.symbol;
	}
	
}
