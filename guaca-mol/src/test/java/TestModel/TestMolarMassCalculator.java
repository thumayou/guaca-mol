package TestModel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import Model.Atom;
import Model.MolarMassCalculator;
import Model.Molecule;
import Model.MoleculeBuilder;

public class TestMolarMassCalculator {

@Test
public void MolarMassCalculatorShouldGive18ForH2O() {
	//Arrange
	Atom hydrogen = new Atom("H",1,"H");
	Atom oxygen = new Atom("O",16,"O");
	Molecule H2O = new MoleculeBuilder().addAtom(oxygen).addAtom(hydrogen).addAtom(hydrogen).setName("H2O").build();
	
	//Act
	double H2OMolarMass = 18;
	double calculatedMass = MolarMassCalculator.calculateMass(H2O);
	//Assert
	assertEquals(H2OMolarMass,calculatedMass,0.001);
	}
}
