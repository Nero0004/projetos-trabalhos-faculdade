package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.dao.UsuarioDAO;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.NavegacaoUtil;
import com.museu.museutrezemaio.util.SegurancaUtil;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;

public class UsuarioCrudController {

    @FXML private TableView<Usuario> tableUsuarios;
    @FXML private TableColumn<Usuario, Number> colId;
    @FXML private TableColumn<Usuario, String> colNome;
    @FXML private TableColumn<Usuario, String> colEmail;
    @FXML private TableColumn<Usuario, String> colPerfil;
    @FXML private TableColumn<Usuario, String> colAtivo;

    @FXML private TextField txtId;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private ComboBox<String> cbPerfil;
    @FXML private CheckBox chkAtivo;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final ObservableList<Usuario> dados = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbPerfil.setItems(FXCollections.observableArrayList("ADMINISTRADOR", "EDITOR", "LEITOR"));

        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()));
        colNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));
        colEmail.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmail()));
        colPerfil.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPerfil()));
        colAtivo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isAtivo() ? "Ativo" : "Inativo"));

        tableUsuarios.setItems(dados);
        tableUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> preencherFormulario(sel));
        recarregarTabela();
    }

    private void preencherFormulario(Usuario u) {
        if (u == null) {
            txtId.clear();
            txtNome.clear();
            txtEmail.clear();
            txtSenha.clear();
            cbPerfil.setValue("LEITOR");
            chkAtivo.setSelected(true);
            return;
        }
        txtId.setText(String.valueOf(u.getId()));
        txtNome.setText(u.getNome());
        txtEmail.setText(u.getEmail());
        txtSenha.clear();
        cbPerfil.setValue(u.getPerfil());
        chkAtivo.setSelected(u.isAtivo());
    }

    @FXML
    private void onNovo() {
        tableUsuarios.getSelectionModel().clearSelection();
        preencherFormulario(null);
    }

    @FXML
    private void onSalvar() {
        String nome = txtNome.getText() == null ? "" : txtNome.getText().trim();
        String email = txtEmail.getText() == null ? "" : txtEmail.getText().trim();
        String senha = txtSenha.getText() == null ? "" : txtSenha.getText();
        String perfil = cbPerfil.getValue();
        boolean ativo = chkAtivo.isSelected();
        boolean isNovo = txtId.getText().isBlank();

        if (nome.isBlank() || email.isBlank() || perfil == null || (isNovo && senha.isBlank())) {
            SegurancaUtil.showError("Validação", "Preencha nome, e-mail, perfil e senha (obrigatória para novos usuários).");
            return;
        }

        try {
            Integer id = isNovo ? null : Integer.parseInt(txtId.getText());
            Usuario u = new Usuario(id, nome, email, senha, perfil, ativo);
            if (isNovo) usuarioDAO.inserir(u);
            else usuarioDAO.atualizar(u);

            recarregarTabela();
            onNovo();
            SegurancaUtil.showInfo("Sucesso", "Usuário salvo com sucesso!");
        } catch (SQLException e) {
            SegurancaUtil.showError("Banco de Dados", e.getMessage());
        }
    }

    private void recarregarTabela() {
        try {
            dados.setAll(usuarioDAO.listar());
        } catch (SQLException e) {
            SegurancaUtil.showError("Banco de Dados", e.getMessage());
        }
    }

    @FXML
    private void onVoltarFeed() {
        NavegacaoUtil.trocarTela(tableUsuarios, "FeedView.fxml", "Museu Treze de Maio — Feed de Notícias", 980, 620);
    }
}