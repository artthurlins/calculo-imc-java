import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATASET.CSV"));
        PrintWriter pw = new PrintWriter(new File("meuNomeCompleto.txt"));

        sc.nextLine();

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] partes = linha.split(";");

            if (partes.length < 4) continue;

            String pesoStr = partes[2].trim().replace(",", ".");
            String alturaStr = partes[3].trim().replace(",", ".");

            double peso = Double.parseDouble(pesoStr);
            double altura = Double.parseDouble(alturaStr);

            double imc = peso / (altura * altura);

            String nomeCompleto = partes[0].trim() + " " + partes[1].trim();
            nomeCompleto = nomeCompleto.toUpperCase();

            nomeCompleto = nomeCompleto.trim().replaceAll("\\s+", " ");

            String imcFormatado = String.format("%.2f", imc).replace(".", ",");

            System.out.println(nomeCompleto + " " + imcFormatado);
            pw.println(nomeCompleto + " " + imcFormatado);
        }
        pw.close();
        sc.close();

    }
}