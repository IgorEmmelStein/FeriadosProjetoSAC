/*
 * Click nbfs:
 * Click nbfs:
 */
package controller;

import classes.Feriado;
import dao.FeriadoDao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellEditEvent;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import util.CalculadoraDiasUteis;

public class CadastroFeriadosController implements Initializable {

    @FXML
    private Button btnAdicionar;
    @FXML
    private Button btnCalcular;
    @FXML
    private Button btnDeletar;
    @FXML
    private DatePicker dataFim;
    @FXML
    private DatePicker dataInicio;
    @FXML
    private DatePicker dataInicioCadastro;
    @FXML
    private TextField txtDescricao;
    @FXML
    private TextField txtTipo;
    @FXML
    private Label numCalculoDatas;

    @FXML
    private TableView<Feriado> tabelaFeriados;
    @FXML
    private TableColumn<Feriado, LocalDate> dataColumn;
    @FXML
    private TableColumn<Feriado, String> descColumn;
    @FXML
    private TableColumn<Feriado, String> tipoColumn;

    private FeriadoDao feriadoDAO;
    private CalculadoraDiasUteis calculadora;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.feriadoDAO = new FeriadoDao();
        this.calculadora = new CalculadoraDiasUteis();

        
        dataColumn.setCellValueFactory(new PropertyValueFactory<>("data"));
        descColumn.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        tipoColumn.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        dataColumn.setCellFactory(column -> new TableCell<Feriado, LocalDate>() {
            @Override
            protected void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(formatter.format(item));
                }
            }
        });

        
        tabelaFeriados.setEditable(true);
        descColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        tipoColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        carregarTabelaFeriados();
    }

    @FXML
    public void onEditCommitDescricao(TableColumn.CellEditEvent<Feriado, String> event) {
        Feriado feriado = event.getRowValue();
        feriado.setDescricao(event.getNewValue());
        try {
            feriadoDAO.update(feriado);
            showAlert("Sucesso", "Feriado atualizado com sucesso!");
        } catch (SQLException e) {
            showAlert("Erro de Banco de Dados", "Não foi possível atualizar o feriado: " + e.getMessage());
        }
    }

    @FXML
    public void onEditCommitTipo(TableColumn.CellEditEvent<Feriado, String> event) {
        Feriado feriado = event.getRowValue();
        feriado.setTipo(event.getNewValue());
        try {
            feriadoDAO.update(feriado);
            showAlert("Sucesso", "Feriado atualizado com sucesso!");
        } catch (SQLException e) {
            showAlert("Erro de Banco de Dados", "Não foi possível atualizar o feriado: " + e.getMessage());
        }
    }

    @FXML
    void btnAdicionar(ActionEvent event) {
        try {
            LocalDate data = dataInicioCadastro.getValue();
            String descricao = txtDescricao.getText();
            String tipo = txtTipo.getText();

            if (data == null || descricao.isEmpty() || tipo.isEmpty()) {
                showAlert("Erro", "Por favor, preencha todos os campos.");
                return;
            }

            Feriado feriado = new Feriado(data, descricao, tipo);
            feriadoDAO.create(feriado);

            showAlert("Sucesso", "Feriado adicionado com sucesso!");

            dataInicioCadastro.setValue(null);
            txtDescricao.clear();
            txtTipo.clear();

            carregarTabelaFeriados();

        } catch (SQLException e) {
            showAlert("Erro de Banco de Dados", "Não foi possível adicionar o feriado: " + e.getMessage());
        }
    }

    @FXML
    void btnDeletar(ActionEvent event) {
        Feriado feriadoSelecionado = tabelaFeriados.getSelectionModel().getSelectedItem();

        if (feriadoSelecionado != null) {
            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Confirmação de Exclusão");
            confirmacao.setHeaderText("Tem certeza que deseja excluir o feriado?");
            confirmacao.setContentText("Feriado: " + feriadoSelecionado.getDescricao());

            Optional<ButtonType> resultado = confirmacao.showAndWait();
            if (resultado.get() == ButtonType.OK) {
                try {
                    feriadoDAO.delete(feriadoSelecionado.getId());
                    showAlert("Sucesso", "Feriado excluído com sucesso!");
                    carregarTabelaFeriados();
                } catch (SQLException e) {
                    showAlert("Erro de Banco de Dados", "Não foi possível excluir o feriado: " + e.getMessage());
                }
            }
        } else {
            showAlert("Nenhum Feriado Selecionado", "Por favor, selecione um feriado na tabela.");
        }
    }

    @FXML
    void btnCalcular(ActionEvent event) {
        try {
            LocalDate inicio = dataInicio.getValue();
            LocalDate fim = dataFim.getValue();

            if (inicio == null || fim == null) {
                showAlert("Erro", "Por favor, selecione as duas datas.");
                return;
            }
            if (inicio.isAfter(fim)) {
                showAlert("Erro", "A data de início deve ser anterior à data de fim.");
                return;
            }

            int diasUteis = calculadora.calcular(inicio, fim);
            numCalculoDatas.setText(diasUteis + "");

        } catch (SQLException e) {
            showAlert("Erro de Cálculo", "Ocorreu um erro ao calcular os dias úteis: " + e.getMessage());
        }
    }

    private void carregarTabelaFeriados() {
        try {
            List<Feriado> feriados = feriadoDAO.readAll();
            ObservableList<Feriado> observableFeriados = FXCollections.observableArrayList(feriados);
            tabelaFeriados.setItems(observableFeriados);
        } catch (SQLException e) {
            showAlert("Erro de Banco de Dados", "Não foi possível carregar os feriados: " + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
