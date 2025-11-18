package estudos_java.modulo01.apurador_de_votos;

import estudos_java.modulo01.apurador_de_votos.apuracao.ApuracaoVotos;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> votos = Arrays.asList(
                "CandidatoA", "CandidatoB", "CandidatoA",
                "CandidatoC", "CandidatoB", "CandidatoA",
                "CandidatoB", "CandidatoC", "CandidatoA",
                "CandidatoB", "CandidatoB", "CandidatoB"
        );

        ApuracaoVotos apuracao = new ApuracaoVotos(votos);

        apuracao.imprimirCandidatosUnicos();
        apuracao.imprimirResultados();
    }
}
