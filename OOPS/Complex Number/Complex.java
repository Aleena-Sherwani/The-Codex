class Complex {
    private double real;
    private double imag;

    // Default constructor
    public Complex() {
        this.real = 0;
        this.imag = 0;
    }

    // Parameterized constructor
    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    // Copy constructor
    public Complex(Complex c) {
        this.real = c.real;
        this.imag = c.imag;
    }

    // Setters

    public void setReal(double real) {
        this.real = real;
    }

    public void setImag(double imag) {
        this.imag = imag;
    }

    // Getters

    public double getReal() {
        return real;
    }

    public double getImag() {
        return imag;
    }

    
    // Addition
    public Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }

    // Subtraction
    public Complex subtract(Complex c) {
        return new Complex(this.real - c.real, this.imag - c.imag);
    }

    // Multiplication
    public Complex multiply(Complex c) {
        double r = this.real * c.real - this.imag * c.imag;
        double i = this.real * c.imag + this.imag * c.real;
        return new Complex(r, i);
    }

    // Division
    public Complex divide(Complex c) {
        double denominator = c.real * c.real + c.imag * c.imag;
        double r = (this.real * c.real + this.imag * c.imag) / denominator;
        double i = (this.imag * c.real - this.real * c.imag) / denominator;
        return new Complex(r, i);
    }

    // Magnitude (length of vector)
    public double magnitude() {
        return Math.sqrt(real * real + imag * imag);
    }

    // To string
    @Override
    public String toString() {
        if (imag >= 0)
            return real + " + " + imag + "i";
        else
            return real + " - " + (-imag) + "i";
    }
}