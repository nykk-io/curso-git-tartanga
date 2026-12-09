package eus.tartanga;

public class App {
    public static void main(String[] args) {
        double media = Notas.media(6.5, 7, 8.25);
        System.out.println("Media: " + media + " · " + Notas.calificacion(media));
    }
}
