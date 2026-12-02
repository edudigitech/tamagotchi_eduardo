import java.util.Scanner;
import java.util.Random;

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

        int manzana = 0;
        int pringles = 0;
        int bocadilloJamon = 0;
        int hamburguesa = 0;
        int ensaladaFruta = 0;
        int tresDelicias = 0;
        int batidoProteina = 0;
        int monsterBlanco = 0;

        boolean menu = false;
        while (!menu) {
            System.out.println(nombre + " || Energia: " + energia + " Hambre: " + hambre + " Felicidad: " + felicidad + " Dinero: " + dinero);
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
                        hambre += 3;
                        energia -= 1;
                        confirmado = true;
                        break;
                    case 2:
                        System.out.println("A que quieres jugar con " + nombre + " ?\n1. Dados\n2. Piedra Papel Tijera");
                        int juego;
                        boolean juegoConfirmado = false;
                        while (!juegoConfirmado) {
                            String entrada2 = sc.nextLine().trim();
                            try {
                                juego = Integer.parseInt(entrada2);

                            } catch (NumberFormatException e) {
                                juego = -1;
                            }
                            switch (juego) {
                                case 1:
                                    System.out.println("llevas a " + nombre + " al casino del barrio a tirar un dado:");
                                    Random dado = new Random();
                                    boolean empate=true;
                                    while (empate) {
                                        int dadoMascota = dado.nextInt(6) + 1;
                                        int dadoCasino = dado.nextInt(6) + 1;
                                        System.out.println(nombre + ": " + dadoMascota + "\nCasino: " + dadoCasino);
                                        if (dadoMascota > dadoCasino) {
                                            felicidad += 2;
                                            dinero += 3;
                                            energia -= 2;
                                            System.out.println(nombre + " gana 3 monedas, " + "eso le da un subidón de dopamina y gana también 2 puntos de felicidad pero la estimulación le cuesta 2 puntos de energía");
                                            empate = false;
                                        } else if (dadoCasino > dadoMascota) {
                                            felicidad--;
                                            System.out.println(nombre + " pierde su tirada y se deprime, -1 punto de felicidad");
                                            empate = false;
                                        } else {
                                            System.out.println("Empate, tirais otra vez");
                                        }
                                    }
                                    juegoConfirmado = true;
                                    break;
                                case 2:
                                    System.out.println("llevas a " + nombre + " a ver al tipo sospechoso que te da unas monedas si le ganas al piedra papel tijeras:\nEscoge que va a hacer:\n1. Piedra\n2. Papel\n3. Tijeras");
                                    int rpsMascota;
                                    boolean confirmarRps = false;
                                    while (!confirmarRps) {
                                        String entrada3 = sc.nextLine().trim();
                                        try {
                                            rpsMascota = Integer.parseInt(entrada3);

                                        } catch (NumberFormatException e) {
                                            rpsMascota = -1;
                                        }
                                        Random rps = new Random();
                                        int rpsOponente = rps.nextInt(3) + 1;
                                        switch (rpsMascota) {
                                            case 1:
                                                if (rpsOponente == 1) {
                                                    System.out.println("Empate, prueba otra vez");
                                                    break;
                                                } else if (rpsOponente == 2) {
                                                    System.out.println("Pierdes, -1 de felicidad");
                                                    felicidad--;
                                                    confirmarRps = true;
                                                    break;
                                                } else {
                                                    System.out.println("Ganas 3 monedas y 2 puntos de felicidad a cambio de 2 puntos de energía");
                                                    felicidad += 2;
                                                    dinero += 3;
                                                    energia -= 2;
                                                    confirmarRps = true;
                                                    break;
                                                }
                                            case 2:
                                                if (rpsOponente == 1) {
                                                    System.out.println(("Ganas 3 monedas y 2 puntos de felicidad a cambio de 2 puntos de energía"));
                                                    felicidad += 2;
                                                    dinero += 3;
                                                    energia -= 2;
                                                    confirmarRps = true;
                                                    break;
                                                } else if (rpsOponente == 2) {
                                                    System.out.println("Empate, prueba otra vez");
                                                    break;
                                                } else {
                                                    System.out.println("Pierdes, -1 de felicidad");
                                                    felicidad--;
                                                    confirmarRps = true;
                                                    break;
                                                }
                                            case 3:
                                                if (rpsOponente == 1) {
                                                    System.out.println("Pierdes, -1 de felicidad");
                                                    felicidad--;
                                                    confirmarRps = true;
                                                    break;
                                                } else if (rpsOponente == 2) {
                                                    System.out.println("Ganas 3 monedas y 2 puntos de felicidad a cambio de 2 puntos de energía");
                                                    felicidad += 2;
                                                    dinero += 3;
                                                    energia -= 2;
                                                    confirmarRps = true;
                                                    break;
                                                } else {
                                                    System.out.println("Empate, prueba otra vez");
                                                    break;
                                                }
                                            default:
                                                System.out.println("invalido");
                                                break;
                                        }
                                    }
                                    juegoConfirmado = true;
                                    break;
                                default:
                                    System.out.println("invalido");
                                    break;
                            }
                        }
                        confirmado = true;
                        break;
                    case 3:
                        System.out.println(nombre + " duerme como un tronco, +4 energía -1 felicidad");
                        energia += 4;
                        felicidad--;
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