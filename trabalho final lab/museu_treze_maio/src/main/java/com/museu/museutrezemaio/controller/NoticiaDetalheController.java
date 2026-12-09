package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.model.Noticia;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.File;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;

public class NoticiaDetalheController {

    private static Noticia noticiaAtual;

    @FXML private Label lblTitulo;
    @FXML private Label lblMetadados;
    @FXML private Label lblResumo;
    @FXML private ImageView imgCapa;
    @FXML private TextArea txtTextoCompleto;

    public static void setNoticiaAtual(Noticia noticia) {
        noticiaAtual = noticia;
    }

    @FXML
    public void initialize() {
        if (noticiaAtual == null) return;

        lblTitulo.setText(noticiaAtual.getTitulo());
        String dataStr = noticiaAtual.getDataPublicacao() != null
                ? noticiaAtual.getDataPublicacao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm"))
                : "Sem data";
        lblMetadados.setText("Categoria: " + noticiaAtual.getCategoria().getNome()
                + "  |  Autor: " + noticiaAtual.getAutor().getNome()
                + "  |  Publicado em: " + dataStr);
        lblResumo.setText(noticiaAtual.getResumo());
        txtTextoCompleto.setText(noticiaAtual.getTexto());

        carregarImagem(noticiaAtual.getImagemCapa());
    }

    private void carregarImagem(String caminho) {
        if (caminho == null || caminho.isBlank()) {
            imgCapa.setVisible(false);
            imgCapa.setManaged(false);
            return;
        }
        try {
            if (caminho.startsWith("http://") || caminho.startsWith("https://")) {
                imgCapa.setImage(new Image(caminho, true));
            } else {
                InputStream is = getClass().getResourceAsStream(caminho);
                if (is != null) {
                    imgCapa.setImage(new Image(is));
                } else {
                    File arquivo = new File(caminho);
                    if (arquivo.exists()) {
                        imgCapa.setImage(new Image(arquivo.toURI().toString()));
                    } else {
                        imgCapa.setVisible(false);
                        imgCapa.setManaged(false);
                    }
                }
            }
        } catch (Exception e) {
            imgCapa.setVisible(false);
            imgCapa.setManaged(false);
        }
    }

    @FXML
    private void onFechar() {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }
}
