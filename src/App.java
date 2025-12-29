public class App {

    public static final String FONDO_NEGRO = "\u001B[40m";
    public static final String FONDO_BLANCO = "\u001B[47m";
    public static final String TEXTO_NEGRO = "\u001B[30m";
    public static final String TEXTO_BLANCO = "\u001B[37m";
    public static final String RESET = "\u001B[0m";

    public static int sacarColumna(String posicion) {
        if (posicion.toLowerCase().contains("a")) {
            return 0;
        } else if (posicion.toLowerCase().contains("b")) {
            return 1;
        } else if (posicion.toLowerCase().contains("c")) {
            return 2;
        } else if (posicion.toLowerCase().contains("d")) {
            return 3;
        } else if (posicion.toLowerCase().contains("e")) {
            return 4;
        } else if (posicion.toLowerCase().contains("f")) {
            return 5;
        } else if (posicion.toLowerCase().contains("g")) {
            return 6;
        } else if (posicion.toLowerCase().contains("h")) {
            return 7;
        }
        return -1;
    }

    public static int sacarFila(String posicion) {
        if (posicion.contains("1")) {
            return 0;
        } else if (posicion.contains("2")) {
            return 1;
        } else if (posicion.contains("3")) {
            return 2;
        } else if (posicion.contains("4")) {
            return 3;
        } else if (posicion.contains("5")) {
            return 4;
        } else if (posicion.contains("6")) {
            return 5;
        } else if (posicion.contains("7")) {
            return 6;
        } else if (posicion.contains("8")) {
            return 7;
        }
        return -1;
    }

    public static void pintarTablero() {
        System.out.println("####################");
        for (int f = 8; f >= 1; f--) {
            System.out.print("##");
            for (int c = 1; c <= 8; c++) {
                if (f % 2 == 0) {
                    if (c % 2 != 0) {
                        System.out.print("██");
                    } else if (c % 2 == 0) {
                        System.out.print("  ");
                    }
                }
                if (f % 2 != 0) {
                    if (c % 2 != 0) {
                        System.out.print("  ");
                    } else if (c % 2 == 0) {
                        System.out.print("██");
                    }
                }
            }
            System.out.println("##");
        }
        System.out.println("####################");

    }

    public static void pintarTableroFinal(int[][] array, int fila, int columna) {
        System.out.println("####################");
        for (int f = 8; f >= 1; f--) {
            System.out.print("##");
            for (int c = 1; c <= 8; c++) {
                pintarXColorOFigura(f, c, fila, columna);
            }
            System.out.println("##");
        }
        System.out.println("####################");
    }

    public static void pintarXColorOFigura(int f, int c, int fila, int columna) {
        if (f % 2 == 0) {
            if (c % 2 != 0) {
                if (f - 1 == fila && c - 1 == columna) {
                    System.out.print(FONDO_BLANCO+"A "+RESET);
                } else if (posicioneValida(f - 1, c - 1, fila, columna)) {
                    System.out.print(FONDO_BLANCO+". "+RESET);
                } else
                    System.out.print(FONDO_BLANCO+"  "+RESET);
            } else if (c % 2 == 0) {
                if (f - 1 == fila && c - 1 == columna) {
                    System.out.print(FONDO_NEGRO+"A "+RESET);
                } else if (posicioneValida(f - 1, c - 1, fila, columna)) {
                    System.out.print(FONDO_NEGRO+". "+RESET);
                } else
                    System.out.print(FONDO_NEGRO+"  "+RESET);
            }
        }
        if (f % 2 != 0) {
            if (c % 2 != 0) {
                if (f - 1 == fila && c - 1 == columna) {
                    System.out.print(FONDO_NEGRO+"A "+RESET);
                } else if (posicioneValida(f - 1, c - 1, fila, columna)) {
                    System.out.print(FONDO_NEGRO+". "+RESET);
                } else
                    System.out.print(FONDO_NEGRO+"  "+RESET);
            } else if (c % 2 == 0) {
                if (f - 1 == fila && c - 1 == columna) {
                    System.out.print(FONDO_BLANCO+"A "+RESET);
                } else if (posicioneValida(f - 1, c - 1, fila, columna)) {
                    System.out.print(FONDO_BLANCO+". "+RESET);
                } else
                    System.out.print(FONDO_BLANCO+"  "+RESET);
            }
        }
    }

    public static void imprimirPosiciones (int fila, int columna){
        System.out.print("Las posiciones válidas son: ");
        for (int f = 8; f >= 1; f--) {
            for (int c = 1; c <= 8; c++) {
                if (posicioneValida(f, c, fila, columna)){
                    System.out.print((char) (c + 96) + "" + f + " ");
                }
            }
        }
    }

    public static boolean posicioneValida(int f, int c, int fila, int columna) {
        if ((Math.abs(fila - f) == Math.abs(columna - c))
                && (!((fila == f) && (columna == c)))) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        int[][] array;
        array = new int[8][8];
        String posicion = "";
        pintarTablero();
        posicion = System.console().readLine("Introduza la posición del alfil, por ejemplo d5: ");
        int fila = sacarFila(posicion);
        int columna = sacarColumna(posicion);
        pintarTableroFinal(array, fila, columna);
        imprimirPosiciones(fila, columna);
    }
}