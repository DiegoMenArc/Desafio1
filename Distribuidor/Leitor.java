package Distribuidor;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Leitor {
    Terminal t;

    public ArrayList<Candidato> lerCsvCandidato(String caminho) {
        t = new Terminal();
        ArrayList<Candidato> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            br.readLine();
            
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(",");

                String id = partes[0].trim();              
                String nome = partes[1].trim();
                String prova = partes[2].trim();
                Candidato c = new Candidato(id, nome, prova);
                lista.add(c);
            }

        } catch (Exception e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }
        return lista;
    }

    public ArrayList<Sala> lerCsvSala(String path){
        ArrayList<Sala> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine();
            
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(",");

                String id = partes[0].trim();              
                String num = partes[1].trim();
                String cap = partes[2].trim();
                String hora = partes[3].trim();
                String provas = partes[4].trim();
                Sala p = new Sala(id, num, cap, hora, provas );
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Erro ao ler CSV: " + e.getMessage());
        }

        return lista;
    }
}

class Candidato{
    private String id_inscricao;
    private String nome;
    private String prova;

    public Candidato(String id, String nome, String prova){
        this.id_inscricao = id;
        this.nome = nome;
        this.prova = prova;
    }

    public String getNome(){
        return this.nome;
    }

    public String getProva(){
        return this.prova;
    }

    public String getId(){
        return this.id_inscricao;
    }
}

class Sala{
    private String id_inscricao;
    private String numero_sala;
    private String capacidade;
    private String horario_prova;
    private String provas;

    public Sala(String id, String num, String cap, String hora, String prova){
        this.id_inscricao = id;
        this.numero_sala = num;
        this.capacidade = cap;
        this.horario_prova = hora;
        this.provas = prova;
    }

    public String getId(){
        return this.id_inscricao;
    }
}
