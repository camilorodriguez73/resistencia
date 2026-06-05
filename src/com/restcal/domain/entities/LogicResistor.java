package com.restcal.domain.entities;

public class LogicResistor {

    private ResistorColors banda1;
    private ResistorColors banda2;
    private ResistorColors banda3; // multiplicador
    private ResistorColors banda4; // tolerancia

    public LogicResistor(ResistorColors b1, ResistorColors b2, ResistorColors b3, ResistorColors b4) {
        this.banda1 = b1;
        this.banda2 = b2;
        this.banda3 = b3;
        this.banda4 = b4;
    }

    public double calcularResistencia() {
        int digitos = banda1.getDigito() * 10 + banda2.getDigito();
        return digitos * banda3.getMultiplicador();
    }

    public String getTolerancia() {
        Double tol = banda4.getTolerancia();
        return (tol != null) ? "±" + tol + "%" : "N/A";
    }

    public String formatearValor(double ohms) {
        if (ohms >= 1_000_000) {
            double v = ohms / 1_000_000;
            return (v == (long) v ? String.valueOf((long) v) : String.valueOf(v)) + " MΩ";
        } else if (ohms >= 1_000) {
            double v = ohms / 1_000;
            return (v == (long) v ? String.valueOf((long) v) : String.valueOf(v)) + " kΩ";
        } else {
            return (ohms == (long) ohms ? String.valueOf((long) ohms) : String.valueOf(ohms)) + " Ω";
        }
    }

    public ResistorColors getBanda1() { return banda1; }
    public ResistorColors getBanda2() { return banda2; }
    public ResistorColors getBanda3() { return banda3; }
    public ResistorColors getBanda4() { return banda4; }

    public void setBanda1(ResistorColors b) { this.banda1 = b; }
    public void setBanda2(ResistorColors b) { this.banda2 = b; }
    public void setBanda3(ResistorColors b) { this.banda3 = b; }
    public void setBanda4(ResistorColors b) { this.banda4 = b; }
}
