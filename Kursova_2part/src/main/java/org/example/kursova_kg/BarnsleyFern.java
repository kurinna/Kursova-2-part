package org.example.kursova_kg;
import java.util.Random;

public class BarnsleyFern {

    private final double[][] transformations = {
            {0.00, 0.00, 0.00, 0.16, 0.00, 0.00},

            {0.85, 0.04, -0.04, 0.85, 0.00, 1.60},

            {0.20, -0.26, 0.23, 0.22, 0.00, 1.60},

            {-0.15, 0.28, 0.26, 0.24, 0.00, 0.44}
    };

    private final Random random = new Random();

    private double currentX = 0.0;
    private double currentY = 0.0;

    public double[] nextPoint() {
        double r = random.nextDouble();

        int funcIndex;
        if (r < 0.01) {
            funcIndex = 0;
        } else if (r < 0.86) {
            funcIndex = 1;
        } else if (r < 0.93) {
            funcIndex = 2;
        } else {
            funcIndex = 3;
        }

        double[] coeffs = transformations[funcIndex];

        double nextX = coeffs[0] * currentX + coeffs[1] * currentY + coeffs[4];
        double nextY = coeffs[2] * currentX + coeffs[3] * currentY + coeffs[5];

        currentX = nextX;
        currentY = nextY;

        return new double[]{currentX, currentY};
    }
}
