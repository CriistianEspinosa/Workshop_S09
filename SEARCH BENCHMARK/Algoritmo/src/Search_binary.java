public class Search_binary {
    public static void main(String[] args) {

        int[] number = {    5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55};

        int search = 40;

        int start = 0;
        int fin = number.length - 1;

        while (start <= fin) {

            int medio = (start + fin) / 2;

            System.out.println("Review: " + number[medio]);

            if (number[medio] == search) {

                System.out.println(
                        ": " + medio
                );

                break;

            } else if (number[medio] < search) {

                start = medio + 1;

            } else {

                fin = medio - 1;
            }
        }
    }
}


