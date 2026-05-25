package org.example;

class PolynomialMultiplier implements MathOperation<Polynomial> {
    @Override
    public Polynomial execute(Polynomial p1, Polynomial p2) {
        int newDegree = p1.getDegree() + p2.getDegree();
        Polynomial result = new Polynomial(newDegree);

        for (int i = 0; i <= p1.getDegree(); i++) {
            for (int j = 0; j <= p2.getDegree(); j++) {
                double currentVal = result.getCoefficient(i + j);
                double multipliedVal = p1.getCoefficient(i) * p2.getCoefficient(j);
                result.setCoefficient(i + j, currentVal + multipliedVal);
            }
        }
        return result;
    }
}
