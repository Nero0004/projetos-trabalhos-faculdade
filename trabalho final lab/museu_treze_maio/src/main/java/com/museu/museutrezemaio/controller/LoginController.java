package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.dao.UsuarioDAO;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.NavegacaoUtil;
import com.museu.museutrezemaio.util.SegurancaUtil;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private Label lblMensagem;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void onEntrar() {
        String email = txtEmail.getText() == null ? "" : txtEmail.getText().trim();
        String senha = txtSenha.getText() == null ? "" : txtSenha.getText();

        if (email.isBlank() || senha.isBlank()) {
            lblMensagem.setText("Preencha o e-mail e a senha.");
            return;
        }

        try {
            Usuario usuario = usuarioDAO.autenticar(email, senha);
            if (usuario == null) {
                lblMensagem.setText("E-mail ou senha inválidos, ou conta inativa.");
            } else {
                SegurancaUtil.setUsuarioLogado(usuario);
                NavegacaoUtil.trocarTela(txtEmail, "FeedView.fxml", "Museu Treze de Maio — Feed de Notícias", 980, 620);
            }
        } catch (SQLException e) {
            SegurancaUtil.showError("Erro de Conexão", e.getMessage());
        }
    }

    @FXML
    private void onAbrirCadastro() {
        NavegacaoUtil.abrirModal("CadastroLeitorView.fxml", "Novo Cadastro — Leitor");
    }
}
