public class ContarChar {

    public static int contar(String texto, char objetivo) {
        if (texto == null || texto.isEmpty()) {
            return 0;
        }

        char primero = texto.charAt(0);

        if (primero == objetivo) {
            return 1 + contar(texto.substring(1), objetivo);
        } else {
            return contar(texto.substring(1), objetivo);
        }
    }

    public static void main(String[] args) {
        System.out.println(contar("programacion", 'o')); // 2
        System.out.println(contar("aaaa", 'a')); // 4
        System.out.println(contar("", 'x')); // 0
    }
}
