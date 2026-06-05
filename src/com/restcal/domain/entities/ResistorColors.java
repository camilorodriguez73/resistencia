package com.restcal.domain.entities;

import java.awt.Color;

public enum ResistorColors {
    NEGRO   ("Negro",    Color.BLACK,                    0, 1,          null),
    CAFE    ("Café",     new Color(139, 69, 19),         1, 10,         1.0),
    ROJO    ("Rojo",     new Color(204, 0, 0),           2, 100,        2.0),
    NARANJA ("Naranja",  new Color(255, 102, 0),         3, 1000,       null),
    AMARILLO("Amarillo", new Color(255, 215, 0),         4, 10000,      null),
    VERDE   ("Verde",    new Color(0, 128, 0),           5, 100000,     0.5),
    AZUL    ("Azul",     new Color(0, 0, 205),           6, 1000000,    0.25),
    VIOLETA ("Violeta",  new Color(139, 0, 139),         7, 10000000,   0.1),
    GRIS    ("Gris",     new Color(128, 128, 128),       8, 100000000,  0.05),
    BLANCO  ("Blanco",   new Color(245, 245, 245),       9, 1000000000, null),
    DORADO  ("Dorado",   new Color(207, 181, 59),        -1, 0,         5.0),
    PLATEADO("Plateado", new Color(192, 192, 192),       -1, 0,         10.0);

    private final String nombre;
    private final Color color;
    private final int digito;
    private final long multiplicador;
    private final Double tolerancia;

    ResistorColors(String nombre, Color color, int digito, long multiplicador, Double tolerancia) {
        this.nombre = nombre;
        this.color = color;
        this.digito = digito;
        this.multiplicador = multiplicador;
        this.tolerancia = tolerancia;
    }

    public String getNombre()        { return nombre; }
    public Color  getColor()         { return color; }
    public int    getDigito()        { return digito; }
    public long   getMultiplicador() { return multiplicador; }
    public Double getTolerancia()    { return tolerancia; }

    @Override
    public String toString() { return nombre; }
}
