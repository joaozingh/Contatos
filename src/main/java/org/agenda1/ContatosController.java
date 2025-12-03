package org.agenda1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ContatosController {

    @FXML private TextField campoNome;
    @FXML private TextField campoTelefone;
    @FXML private TextField campoEmail;

    @FXML private TableView<Contato> tabelaContatos;
    @FXML private TableColumn<Contato, String> colNome;
    @FXML private TableColumn<Contato, String> colTelefone;
    @FXML private TableColumn<Contato, String> colEmail;

    private ObservableList<Contato> listaContatos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar colunas
        colNome.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNome()));
        colTelefone.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTelefone()));
        colEmail.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getEmail()));

        tabelaContatos.setItems(listaContatos);

        // Evento de clique na tabela
        tabelaContatos.getSelectionModel().selectedItemProperty().addListener((obs, old, novo) -> {
            if (novo != null) {
                campoNome.setText(novo.getNome());
                campoTelefone.setText(novo.getTelefone());
                campoEmail.setText(novo.getEmail());
            }
        });
    }

    @FXML
    private void adicionarContato() {
        String nome = campoNome.getText();
        String telefone = campoTelefone.getText();
        String email = campoEmail.getText();

        if (nome.isEmpty()) {
            alerta("Erro", "O nome não pode estar vazio.");
            return;
        }

        listaContatos.add(new Contato(nome, telefone, email));
        limparCampos();
    }

    @FXML
    private void editarContato() {
        Contato selecionado = tabelaContatos.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            alerta("Erro", "Nenhum contato selecionado.");
            return;
        }

        selecionado.setNome(campoNome.getText());
        selecionado.setTelefone(campoTelefone.getText());
        selecionado.setEmail(campoEmail.getText());

        tabelaContatos.refresh();
    }

    @FXML
    private void excluirContato() {
        Contato selecionado = tabelaContatos.getSelectionModel().getSelectedItem();

        if (selecionado == null) {
            alerta("Erro", "Nenhum contato selecionado.");
            return;
        }

        listaContatos.remove(selecionado);
        limparCampos();
    }

    private void limparCampos() {
        campoNome.clear();
        campoTelefone.clear();
        campoEmail.clear();
    }

    private void alerta(String titulo, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}

