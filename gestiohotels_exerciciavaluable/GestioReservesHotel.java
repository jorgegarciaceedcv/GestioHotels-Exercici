package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // TODO: constants del sistema
    //  - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    //  - IVA = 21 (%)

    public static final String TIPUS_ESTANDARD = "Estàndard";
    public static final String TIPUS_SUITE = "Suite";
    public static final String TIPUS_DELUXE = "Deluxe";

    public static final String SERVEI_ESMORZAR = "Esmorzar";
    public static final String SERVEI_GIMNAS = "Gimnàs";
    public static final String SERVEI_SPA = "Spa";
    public static final String SERVEI_PISCINA = "Piscina";

    public static final int CAPACITAT_ESTANDARD = 30;
    public static final int CAPACITAT_SUITE = 20;
    public static final int CAPACITAT_DELUXE = 10;

    public static final float IVA = 0.21f;

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    //  - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    //  - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    //  - Disponibilitat per tipus d'habitació
    //  - Reserves (clau = codi de reserva de 3 dígits)

    public static Scanner sc = new Scanner(System.in);
    public static Random random = new Random();

    public static HashMap<String, Float> preusHabitacions = new HashMap<>();
    public static HashMap<String, Integer> capacitatInicial = new HashMap<>();
    public static HashMap<String, Float> preusServeis = new HashMap<>();
    public static HashMap<String, Integer> disponibilitatHabitacions = new HashMap<>();
    public static HashMap<Integer, ArrayList<String>> reserves = new HashMap<>();
    
    public static void main(String[] args) {
        // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)
        // System.out.println("TODO: implementa el menú i la resta de funcionalitats");
    // }

    inicialitzarPreus();

        int opcio = 0;
        do {
            mostrarMenu();
            opcio = llegirEnter("Seleccion una opció: ");
            gestionarOpcio(opcio);
        } while (opcio != 6);

        System.out.println("Sortint del sistema... Gràcies per utilitzar el gestor de reserves.");
        System.exit(0);
    }

    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()

public static void inicialitzarPreus() {
        preusHabitacions.put(TIPUS_ESTANDARD, 50f);
        preusHabitacions.put(TIPUS_SUITE, 100f);
        preusHabitacions.put(TIPUS_DELUXE, 150f);

        capacitatInicial.put(TIPUS_ESTANDARD, CAPACITAT_ESTANDARD);
        capacitatInicial.put(TIPUS_SUITE, CAPACITAT_SUITE);
        capacitatInicial.put(TIPUS_DELUXE, CAPACITAT_DELUXE);

        disponibilitatHabitacions.put(TIPUS_ESTANDARD, CAPACITAT_ESTANDARD);
        disponibilitatHabitacions.put(TIPUS_SUITE, CAPACITAT_SUITE);
        disponibilitatHabitacions.put(TIPUS_DELUXE, CAPACITAT_DELUXE);

        preusServeis.put(SERVEI_ESMORZAR, 10f);
        preusServeis.put(SERVEI_GIMNAS, 15f);
        preusServeis.put(SERVEI_SPA, 20f);
        preusServeis.put(SERVEI_PISCINA, 25f);
    }

    public static void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
    }

    public static void gestionarOpcio(int opcio) {
        switch (opcio) {
            case 1:
                reservarHabitacio();
                break;
            case 2:
                alliberarHabitacio();
                break;
            case 3:
                consultarDisponibilitat();
                break;
            case 4:
                obtindreReserva();
                break;
            case 5:
                obtindreReservaPerTipus();
                break;
            case 6:
                break;
            default:
                System.out.println("Opción no vàlida.");
        }
    }

    public static void reservarHabitacio() {
        System.out.println("\n===== RESERVAR HABITACIÓ =====");

        String tipusHabitacio = seleccionarTipusHabitacioDisponible();
        if (tipusHabitacio == null) {
            return;
        }

        ArrayList<String> serveis = seleccionarServeis();
        float preuTotal = calcularPreuTotal(tipusHabitacio, serveis);
        int codiReserva = generarCodiReserva();

        ArrayList<String> dadesReserva = new ArrayList<>();
        dadesReserva.add(tipusHabitacio);
        dadesReserva.add(String.valueOf(preuTotal));
        dadesReserva.addAll(serveis);

        reserves.put(codiReserva, dadesReserva);

        int disponibilitatActual = disponibilitatHabitacions.get(tipusHabitacio);
        disponibilitatHabitacions.put(tipusHabitacio, disponibilitatActual - 1);

        System.out.println("Reserva creada amb èxit!");
        System.out.printf("Preu total: %.2f €%n", preuTotal);
        System.out.println("Codi de reserva: " + codiReserva);
    }

    public static void alliberarHabitacio() {
        System.out.println("\n===== ALLIBERAR HABITACIÓ =====");
        int codi = llegirEnter("Introduïu el codi de reserva: ");

        if (!reserves.containsKey(codi)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }

        ArrayList<String> dadesReserva = reserves.get(codi);
        String tipusHabitacio = dadesReserva.get(0);

        reserves.remove(codi);

        int disponibilitatActual = disponibilitatHabitacions.get(tipusHabitacio);
        disponibilitatHabitacions.put(tipusHabitacio, disponibilitatActual + 1);

        System.out.println("Habitació alliberada correctament (" + tipusHabitacio + ").");
    }

    public static void consultarDisponibilitat() {
        System.out.println("\n===== CONSULTAR DISPOBINILITAT =====");
        mostrarDisponibilitatTipus(TIPUS_ESTANDARD);
        mostrarDisponibilitatTipus(TIPUS_SUITE);
        mostrarDisponibilitatTipus(TIPUS_DELUXE);
    }

    public static void obtindreReserva() {
        System.out.println("\n===== CONSULTAR RESERVA =====");
        int codi = llegirEnter("Introduïu el codi de reserva: ");

        if (!reserves.containsKey(codi)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }

        mostrarDadesReserva(codi);
    }

    public static void obtindreReservaPerTipus() {
        System.out.println("\n===== CONSULTAR RESERVES PER TIPUS =====");
        String tipusSeleccionat = seleccionarTipusHabitacio();
        if (tipusSeleccionat == null) {
            return;
        }

        System.out.println("\nReserves del tipus " + tipusSeleccionat + ":");
        boolean trobada = false;

        for (Integer codi : reserves.keySet()) {
            ArrayList<String> dadesReserva = reserves.get(codi);
            if (dadesReserva.get(0).equals(tipusSeleccionat)) {
                mostrarDadesReserva(codi);
                trobada = true;
            }
        }

        if (!trobada) {
            System.out.println("No hi ha reserves per a aquest tipus d'habitació.");
        }
    }

    public static float calcularPreuTotal(String tipusHabitacio, ArrayList<String> serveisSeleccionats) {
        float preuBaseHabitacio = preusHabitacions.get(tipusHabitacio);
        float preuBaseServeis = 0f;

        for (String servei : serveisSeleccionats) {
            preuBaseServeis += preusServeis.get(servei);
        }

        float subtotal = preuBaseHabitacio + preuBaseServeis;
        return subtotal * (1f + IVA);
    }

    public static int generarCodiReserva() {
        int codi;
        do {
            codi = 100 + random.nextInt(900);
        } while (reserves.containsKey(codi));
        return codi;
    }

    static String seleccionarTipusHabitacio() {
        System.out.println("1. " + TIPUS_ESTANDARD);
        System.out.println("2. " + TIPUS_SUITE);
        System.out.println("3. " + TIPUS_DELUXE);
        int opcio = llegirEnter("Elegeix el tipus d'habitació (1, 2 o 3): ");

        switch (opcio) {
            case 1:
                return TIPUS_ESTANDARD;
            case 2:
                return TIPUS_SUITE;
            case 3:
                return TIPUS_DELUXE;
            default:
                System.out.println("Opció no vàlida.");
                return null;
        }
    }

    static String seleccionarTipusHabitacioDisponible() {
        System.out.println("Tipus d'habitació disponibles:");
        mostrarInfoTipus(1, TIPUS_ESTANDARD);
        mostrarInfoTipus(2, TIPUS_SUITE);
        mostrarInfoTipus(3, TIPUS_DELUXE);

        int opcio = llegirEnter("Seleccione tipus d'habitació (1-3): ");
        String tipusSeleccionat;

        switch (opcio) {
            case 1:
                tipusSeleccionat = TIPUS_ESTANDARD;
                break;
            case 2:
                tipusSeleccionat = TIPUS_SUITE;
                break;
            case 3:
                tipusSeleccionat = TIPUS_DELUXE;
                break;
            default:
                System.out.println("Opció no vàlida.");
                return null;
        }

        if (disponibilitatHabitacions.get(tipusSeleccionat) > 0) {
            return tipusSeleccionat;
        } else {
            System.out.println("No queden habitacions disponibles d'aquest tipus.");
            return null;
        }
    }

    static ArrayList<String> seleccionarServeis() {
        ArrayList<String> serveisSeleccionats = new ArrayList<>();

        System.out.println("\nServeis addicionals (0 per a finalitzar):");
        System.out.println("1. " + SERVEI_ESMORZAR + " - " + preusServeis.get(SERVEI_ESMORZAR) + "€");
        System.out.println("2. " + SERVEI_GIMNAS + " - " + preusServeis.get(SERVEI_GIMNAS) + "€");
        System.out.println("3. " + SERVEI_SPA + " - " + preusServeis.get(SERVEI_SPA) + "€");
        System.out.println("4. " + SERVEI_PISCINA + " - " + preusServeis.get(SERVEI_PISCINA) + "€");
        System.out.println("0. Finalitzar");

        int opcio;
        do {
            opcio = llegirEnter("Seleccione servei (1-4, 0 per a finalitzar): ");
            String serveiSeleccionat = null;

            switch (opcio) {
                case 0:
                    break;
                case 1:
                    serveiSeleccionat = SERVEI_ESMORZAR;
                    break;
                case 2:
                    serveiSeleccionat = SERVEI_GIMNAS;
                    break;
                case 3:
                    serveiSeleccionat = SERVEI_SPA;
                    break;
                case 4:
                    serveiSeleccionat = SERVEI_PISCINA;
                    break;
                default:
                    System.out.println("Opció no vàlida.");
            }

            if (serveiSeleccionat != null) {
                if (serveisSeleccionats.contains(serveiSeleccionat)) {
                    System.out.println("Aquest servei ja ha estat seleccionat.");
                } else {
                    serveisSeleccionats.add(serveiSeleccionat);
                    System.out.println("Servei afegit: " + serveiSeleccionat);
                }
            }
        } while (opcio != 0);

        return serveisSeleccionats;
    }

    static void mostrarDadesReserva(int codi) {
        ArrayList<String> dadesReserva = reserves.get(codi);

        System.out.println("Codi de reserva: " + codi);
        System.out.println("Tipus d'habitació: " + dadesReserva.get(0));

        float preuTotal = Float.parseFloat(dadesReserva.get(1));
        System.out.printf("Preu total: %.2f €%n", preuTotal);

        System.out.print("Serveis: ");
        if (dadesReserva.size() > 2) {
            for (int i = 2; i < dadesReserva.size(); i++) {
                System.out.print(dadesReserva.get(i));
                if (i < dadesReserva.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Cap");
        }
    }

    static int llegirEnter(String missatge) {
        int valor = 0;
        boolean correcte = false;
        while (!correcte) {
            System.out.print(missatge);
            if (sc.hasNextInt()) {
                valor = sc.nextInt();
                correcte = true;
            } else {
                System.out.println("Error: Introduïu un número enter.");
                sc.next();
            }
        }
        return valor;
    }

    static void mostrarInfoTipus(int numero, String tipus) {
        int disponibles = disponibilitatHabitacions.get(tipus);
        float preu = preusHabitacions.get(tipus);
        System.out.println(numero + ". " + tipus + " - " + disponibles + " lliures - " + preu + "€");
    }

    static void mostrarDisponibilitatTipus(String tipus) {
        int lliures = disponibilitatHabitacions.get(tipus);
        int capacitat = capacitatInicial.get(tipus);
        int ocupades = capacitat - lliures;

        System.out.println(tipus + ": " + lliures + " lliures, " + ocupades + " ocupades");
    }
}