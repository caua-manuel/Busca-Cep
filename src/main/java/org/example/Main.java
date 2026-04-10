package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);

        // "viacep.com.br/ws/" + 22790679 ou endereco "/json/"
        System.out.println("Digite um cep para buscar: ");
        String endereco = sc.nextLine();

        String busca = "https://viacep.com.br/ws/" + endereco + "/json/";
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri((URI.create(busca)))
                        .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());


        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String jsonCep = gson.toJson(response.body());

        try (FileWriter escrita = new FileWriter("cep.json")) {
            escrita.write(jsonCep);
            System.out.println(response.body());

        }catch (Exception e){
            throw new RuntimeException("Não consegui obter o endereço a partir desse CEP.");
        }



        }
    }
