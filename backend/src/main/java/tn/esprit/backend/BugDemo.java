package tn.esprit.backend;

public class BugDemo {

    // Bug : NullPointerException certaine
    public int longueur() {
        String s = null;
        return s.length();
    }

    // Bug : division par zéro
    public int diviser() {
        int a = 10;
        int b = 0;
        return a / b;
    }

    // Bug : comparaison de String avec ==
    public boolean egal(String x) {
        return x == "admin";
    }

    // Vulnérabilité : mot de passe en dur
    private String password = "admin123";

    // Code smell : code dupliqué
    public int somme1(int a, int b) { int r = a + b; r = r * 2; r = r - 1; return r; }
    public int somme2(int a, int b) { int r = a + b; r = r * 2; r = r - 1; return r; }
}
