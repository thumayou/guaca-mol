package Model;

import java.util.ArrayList;

public class MoleculeBuilder {

	private String name;
	private ArrayList<Atom> atoms;
	
	
	public MoleculeBuilder() {
	this.atoms= new ArrayList<>();
	}
	
	public MoleculeBuilder setName(String name) {
		this.name=name;
		return this;
	}
	
	public MoleculeBuilder setAtoms (ArrayList<Atom> atoms) {
		this.atoms=atoms;
		return this;
	}
	public MoleculeBuilder addAtom(Atom atom) {
		this.atoms.add(atom);
		return this;
	}
	public MoleculeBuilder reset() {
		return new MoleculeBuilder();
	}
	public Molecule build() {
		return new Molecule(this.atoms, this.name);
	}
}
