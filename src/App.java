public class App {
    public static void main(String[] args) throws Exception {
        int num = 0;
        boolean correcto = false;
        do {
            try {
                num = Integer.parseInt(System.console().readLine("Intoduce un numero mayor que 1: "));
                correcto = true;
            }catch (NumberFormatException e) {
                System.out.println("Introduzca un numero entero");
            } catch (Exception e) {
                System.out.println("Error inesperado, intente de nuevo");
            }
        } while (!correcto);
        int suma = 0;
        int n = 0;
        for (int i = 3; i < num; i += 3){
            System.out.print(i+ " ");
            suma +=i;
            n++;
        }
        System.out.println();
        System.out.printf("Desde 1 hasta %d hay %d múltipos de 3 y suman %d",num,n,suma);
    }
}
