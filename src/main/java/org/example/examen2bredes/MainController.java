package org.example.examen2bredes;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen2bredes.controller.EmpleadoController;

public class MainController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtTipo;
    @FXML private TextField txtSalario;
    @FXML private TextField txtAntiguedad;
    @FXML private TextField txtHoras;
    @FXML private TextField txtPagoHora;
    @FXML private TextField txtVentas;
    @FXML private Label lblResultado;

    private EmpleadoController controller = new EmpleadoController();

    @FXML
    public void calcular() {

        double resultado = controller.procesar(
                txtTipo.getText(),
                txtNombre.getText(),
                txtSalario.getText().isEmpty() ? 0 : Double.parseDouble(txtSalario.getText()),
                txtAntiguedad.getText().isEmpty() ? 0 : Integer.parseInt(txtAntiguedad.getText()),
                txtHoras.getText().isEmpty() ? 0 : Integer.parseInt(txtHoras.getText()),
                txtPagoHora.getText().isEmpty() ? 0 : Double.parseDouble(txtPagoHora.getText()),
                txtVentas.getText().isEmpty() ? 0 : Double.parseDouble(txtVentas.getText())
        );

        lblResultado.setText("Salario: " + resultado);
    }
}