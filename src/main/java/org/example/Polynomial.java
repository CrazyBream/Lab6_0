package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Polynomial {
    private final List<Double> coefficients;

    public Polynomial(int degree) {
        this.coefficients = new ArrayList<>(Collections.nCopies(degree + 1, 0.0));
    }

    public void setCoefficient(int power, double value) {
        this.coefficients.set(power, value);
    }

    public double getCoefficient(int power) {
        return this.coefficients.get(power);
    }

    public int getDegree() {
        return this.coefficients.size() - 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int i = getDegree(); i >= 0; i--) {
            double coef = coefficients.get(i);
            if (coef == 0) continue;

            if (!first) {
                sb.append(coef > 0 ? " + " : " - ");
            } else {
                if (coef < 0) sb.append("-");
                first = false;
            }

            double absCoef = Math.abs(coef);
            if (absCoef != 1 || i == 0) {
                if (absCoef == (long) absCoef) {
                    sb.append(String.format("%d", (long) absCoef));
                } else {
                    sb.append(absCoef);
                }
            }

            if (i > 0) {
                sb.append("x");
                if (i > 1) sb.append("^").append(i);
            }
        }
        return sb.length() > 0 ? sb.toString() : "0";
    }
}
