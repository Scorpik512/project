import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class controller {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button dil;
    
    @FXML
    private Button dob;
    
    @FXML
    private Button minus;
    
    @FXML
    private Button plus;

    @FXML
    private TextField field1;
    
    @FXML
    private TextField field2;
    
    @FXML
    private TextField result;

    @FXML
    void click(ActionEvent event) {
        try {
            double num1 = Double.parseDouble(field1.getText());
            double num2 = Double.parseDouble(field2.getText());
            double res = 0;

            Button sourceButton = (Button) event.getSource();

            if (sourceButton == plus) {
                res = num1 + num2;
            } else if (sourceButton == minus) {
                res = num1 - num2;
            } else if (sourceButton == dob) {
                res = num1 * num2;
            } else if (sourceButton == dil) {
                if (num2 == 0) {
                    result.setText("Помилка: Ділення на 0");
                    return;
                }
                res = num1 / num2;
            }

            result.setText(String.valueOf(res));

        } catch (NumberFormatException e) {
            result.setText("Помилка: Невірний формат числа");
        } catch (Exception e) {
            result.setText("Невідома помилка");
        }
    }

    @FXML
    void initialize() {
        assert dil != null : "fx:id=\"dil\" was not injected: check your FXML file.";
        assert dob != null : "fx:id=\"dob\" was not injected: check your FXML file.";
        assert field1 != null : "fx:id=\"field1\" was not injected: check your FXML file.";
        assert field2 != null : "fx:id=\"field2\" was not injected: check your FXML file.";
        assert minus != null : "fx:id=\"minus\" was not injected: check your FXML file.";
        assert plus != null : "fx:id=\"plus\" was not injected: check your FXML file.";
        assert result != null : "fx:id=\"result\" was not injected: check your FXML file.";
        
        result.setText("0.0");
    }

}