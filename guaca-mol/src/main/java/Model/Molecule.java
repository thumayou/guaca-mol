package Model;

import java.util.ArrayList;
import java.util.OptionalDouble;

public class Molecule {

	private final ArrayList<Atom> atoms;
	private final String name;
	private OptionalDouble molarMass;
	
	public Molecule(ArrayList<Atom> atoms, String name) {
		this.atoms=atoms;
		this.name=name;
	
	}
	//Fluent notation for getters
	public ArrayList<Atom> atoms(){
		return this.atoms;
	}
	public String name() {
		return this.name;
	}
	public double molarMass() {
		return this.molarMass.getAsDouble();
	}
	public void add(Atom atom) {
		this.atoms.add(atom);
	}

}
