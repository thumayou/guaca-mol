package Model;

import java.util.ArrayList;

public class Molecule {

	private ArrayList<Atom> atoms;
	private String nom;
	private double molarMass;
	
	public Molecule(ArrayList<Atom> atoms, String nom) {
		this.atoms=atoms;
		this.nom=nom;
		double mass = 0;
		//Since the molecule's molar mass is an information derived from its atoms molar mass, we calculate it to avoid inconsistencies.
		for (Atom atom : atoms) {
			mass+=atom.molarMass();
		}
		
		this.molarMass= mass;
	}
	//Fluent notation for getters
	public ArrayList<Atom> atoms(){
		return this.atoms;
	}
	public String nom() {
		return this.nom;
	}
	public double molarMass() {
		return this.molarMass;
	}
	public void add(Atom atom) {
		this.atoms.add(atom);
	}

}
