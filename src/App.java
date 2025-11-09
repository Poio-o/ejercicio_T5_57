public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Introduzca la altura de la figura: "));
        for (int i = altura; i > 0; i--) {
            if (i == altura) {
                for (int j = 1; j < i; j++) {
                    System.out.print("*");
                }
            } else if (i == 1) {
                for (int j = 1; j < altura - i; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            } else {
                for (int j = 1; j < altura - i; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
                for (int j = 2; j < i; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
