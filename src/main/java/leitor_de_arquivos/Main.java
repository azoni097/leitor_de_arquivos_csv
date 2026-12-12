package leitor_de_arquivo_json;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try{
            BufferedReader leitor = new BufferedReader(new FileReader ("C:\\Users\\12522992651\\Downloads\\ativos.csv"));
            BufferedWriter escritor = new BufferedWriter(new FileWriter ("C:\\Users\\12522992651\\Downloads\\relatorio_de_ativos.csv"));

            String linha = leitor.readLine();
            escritor.write(linha + "criticidade");
            escritor.newLine();

            while((linha = leitor.readLine()) != null){
                String[] dados = linha.split(",");
                String host = dados[0];
                String ip = dados[1];
                String so = dados[2];
                String criticidade;

                if(so.equals("Linux")){
                    criticidade = "Alta";
                } else{
                    criticidade = "Baixa";
                }

                System.out.println("Host: " + host + ", IP: " + ip + ", SO: " + so);
                escritor.write(host + "," + ip + "," + so + "," + criticidade);
                escritor.newLine();
            }

            leitor.close();
            escritor.close();
            System.out.println("O relatorio foi gerado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}