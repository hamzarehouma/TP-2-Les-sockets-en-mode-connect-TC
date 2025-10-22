package model;
import java.io.Serializable;

public class Operation implements Serializable {
    private static final long serialVersionUID = 1L;
    private double operande1;
    private double operande2;
    private String operateur;

    public Operation(double op1, String operateur, double op2) {
        this.operande1 = op1;
        this.operateur = operateur;
        this.operande2 = op2;
    }

    public double getOperande1() { return operande1; }
    public double getOperande2() { return operande2; }
    public String getOperateur() { return operateur; }

    @Override
    public String toString() {
        return operande1 + " " + operateur + " " + operande2;
    }
}
