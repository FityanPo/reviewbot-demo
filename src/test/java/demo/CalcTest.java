package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Tests de la calculatrice : le deuxième échoue volontairement (JUnit -> BLOCKER). */
class CalcTest {

    @Test
    void additionne() {
        assertEquals(4, new Calc().add(2, 2));
    }

    @Test
    void echecVolontaire() {
        assertEquals(5, new Calc().add(2, 2));
    }
}