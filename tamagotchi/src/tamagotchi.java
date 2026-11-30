import java.util.Scanner;

public class tamagotchi {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean listo = false;
        while (!listo) {
            System.out.println("Como se llamará tu mascota");
            String nombre = sc.nextLine();
            System.out.println("Que especie será?\n1.\uD83D\uDC36perro\n2.\uD83D\uDC31gato\n3.\uD83D\uDC39hamster");
            String especie = "";
            boolean valido = false;
            while (!valido) {
                String entrada = sc.nextLine().trim();
                int numEspecie;
                try {
                    numEspecie = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("invalido");
                    continue;
                }
                switch (numEspecie) {
                    case 1:
                        especie = "perro";
                        valido = true;
                        break;
                    case 2:
                        especie = "gato";
                        valido = true;
                        break;
                    case 3:
                        especie = "hamster";
                        valido = true;
                        break;
                    default:
                        System.out.println("invalido");
                        break;
                }
            }
            System.out.println("Tu mascota se llamará " + nombre + " y será un " + especie);
            int confirmar;
            boolean confirmado = false;
            while (!confirmado) {
                System.out.println("Quieres continuar o hacer cambios?\n1. Continuar\n2. Quiero cambiar algo");
                String entrada = sc.nextLine().trim();
                try {
                    confirmar = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    confirmar = -1;
                }
                switch (confirmar) {
                    case 1:
                        listo = true;
                        confirmado = true;
                        break;
                    case 2:
                        confirmado = true;
                        break;
                    default:
                        System.out.println("invalido");
                        break;
                }
            }
        }
        int energia;
        int hambre;
        int felicidad;
        int dinero;

    }
}