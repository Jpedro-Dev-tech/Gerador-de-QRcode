package application;
import application.entities.QRCode;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o conteúdo para gerar o QR Code: ");
        String conteudo = sc.nextLine();

        if (conteudo.isBlank()) {
            System.out.println("Erro: o conteúdo não pode estar vazio!");
        }else{
            System.out.println("Conteúdo recebido com sucesso!");
            System.out.println("Preparando geração do QR Code...");
            QRCode qrCode = new QRCode();
            qrCode.setConteudo(conteudo);
            qrCode.setCaminhoArquivo("C:/GeradorQRCode/qrcode.png");
            qrCode.gerarQRCode();
        }
    }
}