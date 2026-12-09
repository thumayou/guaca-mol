package Model;

import java.util.ArrayList;

public abstract class MolarMassCalculator {

	public static double calculateMass ( Molecule molecule ) {
		ArrayList<Atom> atoms = molecule.atoms();
		int mass=0;
		for (Atom atom : atoms) {
			mass+= atom.molarMass();
		}
		return mass;
		
	}
	
}
