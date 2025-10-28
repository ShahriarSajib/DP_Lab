/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import static java.lang.Double.NaN;
import static java.lang.Math.log;
import static java.lang.Math.log10;
import static java.lang.Math.pow;

public class Calculator {

    // Strategy interface
    interface BiOperation {
        double execute(double a, double b);
    }

    // Concrete strategies
    class Normal implements BiOperation {
        public double execute(double a, double b) { return b; }
    }
    class Add implements BiOperation {
        public double execute(double a, double b) { return a+b; }
    }
    class Subtract implements BiOperation {
        public double execute(double a, double b) { return a-b; }
    }
    class Multiply implements BiOperation {
        public double execute(double a, double b) { return a*b; }
    }
    class Divide implements BiOperation {
        public double execute(double a, double b) { return a/b; }
    }
    class  XpowerOfy implements BiOperation {
        public double execute(double a, double b) { return Math.pow(a,b); }
    }


    // Context
    class Calculator1 {
        private BiOperation operation;
        public void setOperation(BiOperation operation) { this.operation = operation; }
        public double calculate(double a, double b) { return operation.execute(a, b); }
    }


    // Strategy interface Mono
    interface MonoOperation {
        double execute(double num);
    }

    // Concrete strategies
    class Square implements MonoOperation {
        public double execute(double num) { return num*num; }
    }
    class Sqrt implements MonoOperation {
        public double execute(double num) { return Math.sqrt(num); }
    }
    class OnedividedBy implements MonoOperation {
        public double execute(double num) { return 1/num; }
    }
    class Sin implements MonoOperation {
        public double execute(double num) { return Math.toRadians(num); }
    }
    class Cos implements MonoOperation {
        public double execute(double num) { return Math.toRadians(num); }
    }
    class  Tan implements MonoOperation {
        public double execute(double num) {
            if (num == 0 || num % 180 == 0) {
                return 0.0;
            }
            if (num % 90 == 0.0 && num % 180 != 0.0) {
                return NaN;
            }
        }
    }
        class Log implements MonoOperation {
            public double execute(double num)  { return Math.log10(num); }
        }
        class  Ln implements MonoOperation {
            public double execute(double num) { return Math.log(num); }
        }
    class Rate implements MonoOperation {
        public double execute(double num) { return num/100; }
    }
    class  Abs implements MonoOperation {
        public double execute(double num) { return Math.abs(num); }
    }


    // Context
    class Calculator2 {
        private MonoOperation operation;
        public void setOperation(MonoOperation operation) { this.operation = operation; }
        public double calculate(double num) { return operation.execute(num); }
    }

    public enum BiOperatorModes {
        normal
    }
    Double a,b;
    private BiOperatorModes mode = BiOperatorModes.normal;
    Calculator1 calc;


    public Double calculateBi(Calculator1 calc;BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            a= 0.0;
            b= num;
            mode = newMode;
            return NaN;
        } else {
            a= num;
            b = calculateBiImpl();
            mode = newMode;
            return a;
        }
    }

    public Double calculateEqual(Double num) {
        return calculateBi(BiOperatorModes.normal, num);
    }

    public Double reset() {
        a= 0.0;
        b = 0.0;
        mode = BiOperatorModes.normal;

        return NaN;
    }


}

