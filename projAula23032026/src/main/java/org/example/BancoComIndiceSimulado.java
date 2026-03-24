package org.example;

import java.util.HashMap;
import java.util.Map;

public class BancoComIndiceSimulado {

    // Tabela => cliente tem id
    private Map<Integer, Cliente> tabela;

    // Raiz do índice
    private NoIndice raiz;

    public BancoComIndiceSimulado(){
        tabela = new HashMap<>();
        // Chamar aqui alguns métodos
        carregarTabela();
        montarIndice();
    }

    private void carregarTabela(){
        tabela.put(101, new Cliente(101, "Ana", "Araraquara"));
        tabela.put(205, new Cliente(205, "Bruno", "Matão"));
        tabela.put(310, new Cliente(310, "Carla", "Ribeirão Preto"));
        tabela.put(450, new Cliente(450, "Diego", "São Carlos"));
        tabela.put(520, new Cliente(520, "Elisa", "Campinas"));
        tabela.put(610, new Cliente(610, "Fabio", "Franca"));
    }
    private void montarIndice(){
        raiz = new NoIndice(false);
        raiz.chaves.add(310);
        raiz.chaves.add(520);


        NoIndice folha1 = new NoIndice(true);
        folha1.chaves.add(101);
        folha1.chaves.add(250);

        NoIndice folha2 = new NoIndice(true);
        folha2.chaves.add(310);
        folha2.chaves.add(450);

        NoIndice folha3 = new NoIndice(true);
        folha3.chaves.add(520);
        folha3.chaves.add(610);

        raiz.filhos.add(folha1);
        raiz.filhos.add(folha2);
        raiz.filhos.add(folha3);

    }

    public Cliente buscaClientePorId(int idBuscado){
        System.out.println("Iniciando a busca pelo cliente Id: " + idBuscado + "...");
        boolean encontrado = buscaNoIndice(raiz, idBuscado);

        if (encontrado){
            System.out.println("Id encontrado no índice. Buscando registro na tebela ...");
            return tabela.get(idBuscado);
        }else{
            System.out.println("Id não encontrado no índice.");
            return null;
        }
    }

    private boolean buscaNoIndice(NoIndice no, int valor) {
        System.out.println("Visitando nó índice: " + no.chaves);
        int i = 0;

        while (i < no.chaves.size() && valor > no.chaves.get(i)){
            i++;
        }
        if (no.folha){
            if (no.chaves.contains(valor)){
                System.out.println("Id: "+ valor + " encontrado na folha " + no.chaves);
                return true;
            }else{
                System.out.println("Chaguei na folha " + no.chaves + " e não encontrei o Id");
                return false;
            }
        }

        System.out.println("Descendo para o filho " + i + "...");
        return buscaNoIndice(no.filhos.get(i), valor);
    }
}
