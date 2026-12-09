package com.museu.museutrezemaio.util;

import com.museu.museutrezemaio.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class NavegacaoUtil {

    public static void trocarTela(Node origem, String fxmlNome, String titulo, double largura, double altura) {
        try {
            URL url = HelloApplication.class.getResource("/com/museu/museutrezemaio/view/" + fxmlNome);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();
            Stage stage = (Stage) origem.getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, largura, altura));
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            SegurancaUtil.showError("Erro de Navegação", "Não foi possível abrir a tela " + fxmlNome + ": " + e.getMessage());
        }
    }

    public static <v> v abrirModal(String fxmlNome, String titulo) {
        try {
            URL url = HelloApplication.class.getResource("/com/museu/museutrezemaio/view/" + fxmlNome);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();
            Stage modal = new Stage();
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.setTitle(titulo);
            modal.setScene(new Scene(root));
            modal.showAndWait();
            return loader.getController();
        } catch (IOException e) {
            SegurancaUtil.showError("Erro de Janela", "Não foi possível abrir " + fxmlNome + ": " + e.getMessage());
            return null;
        }
    }
}
