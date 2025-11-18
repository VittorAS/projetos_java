package estudos_java.modulo01.apurador_de_votos.apuracao;

import java.util.*;

public class ApuracaoVotos {

    private Map<String, Integer> contagemVotos;
    private Set<String> candidatosUnicos;

    public ApuracaoVotos(List<String> votos) {
        this.contagemVotos = new TreeMap<>();
        this.candidatosUnicos = new TreeSet<>();

        this.processarVotos(votos);
    }

    public void processarVotos(List<String> votos) {
        for(String candidato : votos) {
            this.candidatosUnicos.add(candidato);
            int contagemAtual = this.contagemVotos.getOrDefault(candidato, 0);
            this.contagemVotos.put(candidato, contagemAtual+1);
        }
    }

    public void imprimirCandidatosUnicos(){
        System.out.println("--- Candidatos que receberam Votos: ---:");
        System.out.println(this.candidatosUnicos);
    }

    public void imprimirResultados(){
        System.out.println("--- Resultados da Apuração: ---:");
        for(Map.Entry<String, Integer> entry : this.contagemVotos.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " voto(s).");
        }
    }
}
