import java.util.Scanner; 

public class EscolhaModulos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] perguntas = {
            "Dificuldade para contratar e integrar?",
            "Avaliacao de desempenho manual?",
            "Falta de treinamento padronizado?",
            "Sem plano de carreira e sucessao?",
            "Sem indicadores para decidir?"
        };
        String[] modulos = {
            "Recruiting e Onboarding",
            "Performance & Goals",
            "Learning",
            "Succession & Development",
            "Workforce Analytics"
        };

        System.out.println("Modulo base: Employee Central");
        System.out.println("Responda 1 = sim, 0 = nao");

        int i = 0;
        int total = 1; // Employee Central ja conta
        while (i < perguntas.length) {
            System.out.println(perguntas[i]);
            int resposta = sc.nextInt();
            if (resposta == 1) {
                System.out.println("Recomendado: " + modulos[i]);
                total++;
            }
            i++;
        }
        System.out.println("Total de modulos recomendados: " + total);
    }
}

/// O     SITEMA FUNCIONA COMO UM QUESTIONÁRIO COM GABARITO, TENDO DUAS LISTAS DO MESMO TAMANHO: UM DE PERGUNTAS SOBRE RH E OUTRA COM O MODULO DO SUCCESSFACTORS QUE RESOLVE CADA UM. O EMPLOYEECENTRAL JÁ ENTRA COMO BASE, ENTAO
///// A CONTAGEM COMECA EM 1, DEPOIS UM LACO WHILE PERCORRE AS PERGUNTAS UMA A UMA, SE O USUARIO RESPONDE SIM(1), O PROGRAMA RECOMENDA O MODULO DA MESMA POSIÇÃO, JÁ SE RESPONDE NAO, ELE SEGUE PARA A PROXIMA.
/// NO FIM O PROGRAMA MOSTRA QUANTOS MODULOS A EMPRESA PRECISA
