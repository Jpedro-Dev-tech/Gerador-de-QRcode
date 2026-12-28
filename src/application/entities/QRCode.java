package application.entities;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import java.io.IOException;
import java.nio.file.Path;

public class QRCode {
    private String conteudo;
    private int largura = 300;
    private int altura = 300;
    private String caminhoArquivo;

    public QRCode() {
    }

    public QRCode(String conteudo, int largura, int altura, String caminhoArquivo) {
        this.conteudo = conteudo;
        this.largura = largura;
        this.altura = altura;
        this.caminhoArquivo = caminhoArquivo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public int getLargura() {
        return largura;
    }

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public String getCaminhoArquivo() {
        return caminhoArquivo;
    }

    public void setCaminhoArquivo(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public boolean gerarQRCode() {
        if (!validarConteudo()) {
            System.out.println("Erro ao gerar QR code: conteúdo inválido!");
            return false;
        }

        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(conteudo, BarcodeFormat.QR_CODE, largura, altura);
            MatrixToImageWriter.writeToPath(matrix, "PNG", Path.of("qrcode.png"));

            System.out.println("QR code gerado com sucesso!");
            return true;
        } catch (WriterException | IOException e) {
            System.out.println("Erro ao gerar QR code: " + e.getMessage());
            return false;
        }
    }

    public void salvarImagem() {
    }

    public boolean validarConteudo() {
        if (conteudo == null ||  conteudo.isBlank()) {
            return false;
        }else{
            return true;
        }
    }
}
