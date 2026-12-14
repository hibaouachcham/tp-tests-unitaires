package ma.ensa.tp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator(); // Arrange commun à tous les tests
    }

    @Test
    void additionDeuxEntiers() {
        int resultat = calculator.add(5, 3); // Act
        assertEquals(8, resultat);           // Assert
    }
    @Test
    void soustractionResultatNegatif() {
        assertEquals(-2, calculator.subtract(3, 5));
    }

    @Test
    void multiplicationDeuxEntiers() {
        assertEquals(24, calculator.multiply(6, 4));
    }

    @Test
    void divisionAvecResultatDecimal() {
        assertEquals(3.5, calculator.divide(7, 2), 1e-9);
    }

    @Test
    void totalFacturePrixFoisQuantite() {
        assertEquals(360.0, calculator.calculateTotal(120, 3), 1e-9);
    }

    @Test
    void remiseDixPourCent() {
        assertEquals(450.0, calculator.applyDiscount(500, 10), 1e-9);
    }
    // --- CAS D'EXCEPTIONS (assertThrows) ---

    @Test
    void divisionParZeroLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void totalAvecPrixNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(-10, 2));
    }

    @Test
    void totalAvecQuantiteZeroLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateTotal(10, 0));
    }

    @Test
    void remiseAvecMontantNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(-100, 10));
    }

    @Test
    void remiseAvecTauxNegatifLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(100, -1));
    }

    @Test
    void remiseAvecTauxSuperieurACentLeveException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.applyDiscount(101, 101));
    }
    @Test
    void remiseCentPourcent() {
        assertEquals(0.0, calculator.applyDiscount(500, 100), 1e-9);
    }

}