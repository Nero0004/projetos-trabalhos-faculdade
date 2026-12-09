package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.dao.UsuarioDAO;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.SegurancaUtil;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;

public class CadastroLeitorController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void onCadastrar() {
        String nome = txtNome.getText() == null ? "" : txtNome.getText().trim();
        String email = txtEmail.getText() == null ? "" : txtEmail.getText().trim();
        String senha = txtSenha.getText() == null ? "" : txtSenha.getText();

        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            SegurancaUtil.showError("Validação", "Todos os campos são obrigatórios.");
            return;
        }

        try {
            Usuario novo = new Usuario(null, nome, email, senha, "LEITOR", true);
            usuarioDAO.inserir(novo);
            SegurancaUtil.showInfo("Sucesso", "Cadastro realizado! Faça login para acessar o feed.");
            fechar();
        } catch (SQLException e) {
            SegurancaUtil.showError("Erro ao Cadastrar", "Verifique se o e-mail já não está em uso.\n" + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        fechar();
    }

    private void fechar() {
        Stage stage = (Stage) txtNome.getScene().getWindow();
        stage.close();
    }
}
