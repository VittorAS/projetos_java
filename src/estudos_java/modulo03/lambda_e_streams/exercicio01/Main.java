package estudos_java.modulo03.lambda_e_streams.exercicio01;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> nomes = Arrays.asList("Ana", "Beto", "Carlos", "Ana", "Daniel");

        System.out.println(nomes);

         nomes.stream()
                 .filter(s -> s.startsWith("A") || s.startsWith("B"))
                 .map(String::toUpperCase)
                 .distinct()
                 .sorted()
                 .forEach(System.out::println);
    }
}
