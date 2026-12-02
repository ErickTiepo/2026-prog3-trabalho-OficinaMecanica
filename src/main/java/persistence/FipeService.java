/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FipeService {

    private String requisitarJson(String endereco) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(endereco).toURL().openConnection();
        conexao.setRequestMethod("GET");
        conexao.setConnectTimeout(5000);
        conexao.setReadTimeout(5000);

        InputStream entrada = conexao.getInputStream();
        Scanner scanner = new Scanner(entrada, StandardCharsets.UTF_8.name());
        String json = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
        scanner.close();
        conexao.disconnect();
        return json;
    }

    public List<String> buscarMarcas() throws Exception {
        String json = requisitarJson("https://parallelum.com.br/fipe/api/v1/carros/marcas");
        return extrairItens(json);
    }

    public List<String> buscarModelos(String codigoMarca) throws Exception {
        String json = requisitarJson("https://parallelum.com.br/fipe/api/v1/carros/marcas/" + codigoMarca + "/modelos");
        String parteModelos = json.split("\"anos\"")[0];
        return extrairItens(parteModelos);
    }

    private List<String> extrairItens(String json) {
        List<String> lista = new ArrayList<>();
        Pattern padrao = Pattern.compile("\"codigo\":\"?([^\"]+?)\"?,\"nome\":\"([^\"]+?)\"");
        Matcher matcher = padrao.matcher(json);

        while (matcher.find()) {
            String codigo = matcher.group(1);
            String nome = matcher.group(2);
            lista.add(codigo + " - " + nome);
        }
        return lista;
    }
}