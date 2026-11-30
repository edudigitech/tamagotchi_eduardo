import java.util.Scanner;

public class tamagotchi {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean listo = false;
        String nombre = "";
        while (!listo) {
            System.out.println("Como se llamará tu mascota");
            nombre = sc.nextLine();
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

        int energia = 5;
        int hambre = 5;
        int felicidad = 5;
        int dinero = 0;
        boolean menu = false;

        while (!menu) {
            System.out.println(nombre + " Energia: " + energia + " Hambre " + hambre + " Felicidad: " + felicidad + " Dinero: " + dinero);
            System.out.println("Qué quieres hacer?\n1. Dar de comer\n2. Jugar\n3. Dormir\n4. Tienda\n5. Ver estado\n6. Salir");
            int opcion;
            boolean confirmado = false;
            while (!confirmado) {
                String entrada = sc.nextLine().trim();
                try {
                    opcion = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    opcion = -1;
                }
                switch (opcion) {
                    case 1:
                        System.out.println("Das de comer a " + nombre + ", +3 hambre -1 energía");
                        hambre = hambre + 3;
                        energia = energia - 1;
                        confirmado = true;
                        break;
                    case 2:
                        System.out.println("A que quieres jugar con " + nombre + " ?");
                        int juego;
                        boolean confirmado = false;
                        while (!confirmado) {
                            String entrada2 = sc.nextLine().trim();
                            try {
                                juego = Integer.parseInt(entrada2);

                            } catch (NumberFormatException e) {
                                juego = -1;
                            }
                            switch (juego) {
                                
                            }
                        }
                        confirmado = true;
                        break;
                    case 3:
                        System.out.println(nombre + " duerme como un tronco, +4 energía -1 felicidad");
                        energia = energia + 4;
                        felicidad = felicidad -1;
                        confirmado = true;
                        break;
                    case 4:
                        confirmado = true;
                        break;
                    case 5:
                        confirmado = true;
                        break;
                    case 6:
                        menu = true;
                        confirmado = true;
                        System.out.println("Hasta pronto :)");
                        break;
                    default:
                        System.out.println("invalido");
                        break;
                }
            }
        }
    }
}