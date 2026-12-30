package demo;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculatrice de démonstration : défauts volontaires de chaque sévérité pour tester ReviewBot.
 */
public class Calc {

    /** Additionne deux entiers. */
    public int add(int a, int b) {
        return (a + b); // INFO : parenthèses inutiles (PMD UselessParentheses)
    }

    /** Soustrait b de a. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Divise a par b.
     *
     * @param c paramètre qui n'existe pas (erreur javadoc -> MAJOR)
     * @return le quotient, voir {@link ClasseInexistante}
     */
    public int divide(int a, int b) {
        return a / b;
    }

    /** Teste une chaîne : le test null est cassé (PMD BrokenNullCheck -> MAJOR). */
    public boolean notEmpty(String s) {
        return s != null || s.length() > 0;
    }

    /** Un break en fin de boucle (PMD AvoidBranchingStatementAsLastInLoop -> MAJOR). */
    public int first(int[] values) {
        int result = 0;
        for (int v : values) {
            result = v;
            break;
        }
        return result;
    }

    public String describe(int n) { // pas de javadoc, accolades sur une ligne (checkstyle -> MINOR)
        String result = "";
        if (n < 0) { result = "negatif"; }
        else if (n == 0) { result = "zero"; }
        else { result = "grand"; }
        List<String> unused = new ArrayList<>(); // variable inutilisée (PMD -> MINOR)
        var test = 10;
        return result;
    }

    /** Compare une chaîne à un entier : toujours faux (Error Prone EqualsIncompatibleType -> MAJOR). */
    public boolean same(String s, int n) {
        return s.equals(n);
    }
}
