package Model;

import java.util.ArrayList;

public class Molecule {

	private final ArrayList<Atom> atoms;
	private final String name;
	private final double molarMass;
	
	public Molecule(ArrayList<Atom> atoms, String name, double molarMass) {
		this.atoms=atoms;
		this.name=name;
		this.molarMass=molarMass;
	}
	//Fluent notation for getters
	public ArrayList<Atom> atoms(){
		return this.atoms;
	}
	public String name() {
		return this.name;
	}
	public double molarMass() {
		return this.molarMass;
	}
	public void add(Atom atom) {
		this.atoms.add(atom);
	}

}
