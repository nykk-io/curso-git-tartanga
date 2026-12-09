package eus.tartanga;

public class Notas {

    public static double media(double... notas) {
        if (notas.length == 0) {
            throw new IllegalArgumentException("No hay notas");
        }
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public static boolean aprobado(double nota) {
        return nota >= 5;
    }

    public static String calificacion(double nota) {
        if (nota < 5) return "Insuficiente";
        if (nota < 6) return "Suficiente";
        if (nota < 7) return "Bien";
        if (nota < 9) return "Notable";
        return "Sobresaliente";
    }
}
