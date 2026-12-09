package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.dao.UsuarioDAO;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.SegurancaUtil;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;

public class MeuPerfilController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtNovaSenha;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    public void initialize() {
        Usuario logado = SegurancaUtil.getUsuarioLogado();
        if (logado != null) {
            txtNome.setText(logado.getNome());
            txtEmail.setText(logado.getEmail());
        }
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText() == null ? "" : txtNome.getText().trim();
        String email = txtEmail.getText() == null ? "" : txtEmail.getText().trim();
        String novaSenha = txtNovaSenha.getText() == null ? "" : txtNovaSenha.getText();

        if (nome.isBlank() || email.isBlank()) {
            SegurancaUtil.showError("Validação", "Nome e e-mail não podem ficar em branco.");
            return;
        }

        try {
            Usuario logado = SegurancaUtil.getUsuarioLogado();
            logado.setNome(nome);
            logado.setEmail(email);
            logado.setSenha(novaSenha);

            usuarioDAO.atualizar(logado);
            SegurancaUtil.showInfo("Sucesso", "Seus dados foram atualizados!");
            ((Stage) txtNome.getScene().getWindow()).close();
        } catch (SQLException e) {
            SegurancaUtil.showError("Erro ao Atualizar", e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        ((Stage) txtNome.getScene().getWindow()).close();
    }
}