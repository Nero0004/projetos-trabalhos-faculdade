package com.museu.museutrezemaio.controller;

import com.museu.museutrezemaio.dao.CategoriaDAO;
import com.museu.museutrezemaio.dao.NoticiaDAO;
import com.museu.museutrezemaio.model.Categoria;
import com.museu.museutrezemaio.model.Noticia;
import com.museu.museutrezemaio.model.Usuario;
import com.museu.museutrezemaio.util.NavegacaoUtil;
import com.museu.museutrezemaio.util.SegurancaUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

public class FeedController {

    @FXML private Label lblUsuarioLogado;
    @FXML private Button btnGerenciarNoticias;
    @FXML private Button btnGerenciarCategorias;
    @FXML private Button btnGerenciarUsuarios;

    @FXML private ComboBox<Categoria> cbFiltroCategoria;
    @FXML private TextField txtBusca;

    @FXML private TableView<Noticia> tableFeed;
    @FXML private TableColumn<Noticia, String> colDestaque;
    @FXML private TableColumn<Noticia, String> colTitulo;
    @FXML private TableColumn<Noticia, String> colCategoria;
    @FXML private TableColumn<Noticia, String> colAutor;
    @FXML private TableColumn<Noticia, String> colData;
    @FXML private TableColumn<Noticia, String> colResumo;

    private final NoticiaDAO noticiaDAO = new NoticiaDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private final ObservableList<Noticia> noticias = FXCollections.observableArrayList();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @FXML
    public void initialize() {
        configurarPermissoes();
        configurarTabela();
        carregarCategorias();
        atualizarFeed();
    }

    private void configurarPermissoes() {
        Usuario u = SegurancaUtil.getUsuarioLogado();
        lblUsuarioLogado.setText("Olá, " + u.getNome() + " (" + u.getPerfil() + ")");

        boolean isAdmin = "ADMINISTRADOR".equals(u.getPerfil());
        boolean isEditor = "EDITOR".equals(u.getPerfil());

        btnGerenciarNoticias.setVisible(isAdmin || isEditor);
        btnGerenciarNoticias.setManaged(isAdmin || isEditor);

        btnGerenciarCategorias.setVisible(isAdmin);
        btnGerenciarCategorias.setManaged(isAdmin);

        btnGerenciarUsuarios.setVisible(isAdmin);
        btnGerenciarUsuarios.setManaged(isAdmin);
    }

    private void configurarTabela() {
        colDestaque.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isDestaque() ? "★ DESTAQUE" : ""));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colCategoria.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategoria().getNome()));
        colAutor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor().getNome()));
        colData.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getDataPublicacao() != null ? c.getValue().getDataPublicacao().format(fmt) : "-"
        ));
        colResumo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getResumo()));

        tableFeed.setItems(noticias);
        tableFeed.setRowFactory(tv -> {
            TableRow<Noticia> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    abrirDetalhes(row.getItem());
                }
            });
            return row;
        });
    }

    private void carregarCategorias() {
        try {
            ObservableList<Categoria> lista = FXCollections.observableArrayList();
            lista.add(new Categoria(null, "Todas as categorias", null));
            lista.addAll(categoriaDAO.listar());
            cbFiltroCategoria.setItems(lista);
            cbFiltroCategoria.getSelectionModel().selectFirst();
        } catch (SQLException e) {
            SegurancaUtil.showError("Banco de Dados", e.getMessage());
        }
    }

    @FXML
    private void onFiltrar() {
        atualizarFeed();
    }

    @FXML
    private void onLimparFiltro() {
        cbFiltroCategoria.getSelectionModel().selectFirst();
        txtBusca.clear();
        atualizarFeed();
    }

    private void atualizarFeed() {
        try {
            Categoria cat = cbFiltroCategoria.getValue();
            Integer idCategoria = (cat != null) ? cat.getId() : null;
            String termo = txtBusca.getText();
            noticias.setAll(noticiaDAO.listarFeed(idCategoria, termo));
        } catch (SQLException e) {
            SegurancaUtil.showError("Erro ao Carregar Feed", e.getMessage());
        }
    }

    @FXML
    private void onLerNoticia() {
        Noticia selecionada = tableFeed.getSelectionModel().getSelectedItem();
        if (selecionada == null) {
            SegurancaUtil.showError("Atenção", "Selecione uma notícia na tabela para ler.");
            return;
        }
        abrirDetalhes(selecionada);
    }

    private void abrirDetalhes(Noticia noticia) {
        NoticiaDetalheController.setNoticiaAtual(noticia);
        NavegacaoUtil.abrirModal("NoticiaDetalheView.fxml", noticia.getTitulo());
    }

    @FXML
    private void onMeuPerfil() {
        NavegacaoUtil.abrirModal("MeuPerfilView.fxml", "Editar Meus Dados");
        configurarPermissoes();
    }

    @FXML
    private void onGerenciarNoticias() {
        NavegacaoUtil.trocarTela(tableFeed, "NoticiaCrudView.fxml", "Gerenciar Notícias", 960, 640);
    }

    @FXML
    private void onGerenciarCategorias() {
        NavegacaoUtil.trocarTela(tableFeed, "CategoriaCrudView.fxml", "Gerenciar Categorias", 760, 480);
    }

    @FXML
    private void onGerenciarUsuarios() {
        NavegacaoUtil.trocarTela(tableFeed, "UsuarioCrudView.fxml", "Gerenciar Usuários", 860, 540);
    }

    @FXML
    private void onSair() {
        SegurancaUtil.logout();
        NavegacaoUtil.trocarTela(tableFeed, "LoginView.fxml", "Museu Treze de Maio — Login", 420, 340);
    }
}
