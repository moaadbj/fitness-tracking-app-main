package ulb.views;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class BaseGenericViewController {
    /**
     * Show an alert with the given string.
     *
     * @param message The string to show in the alert.
     */
    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }

    public void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.showAndWait();
    }

    /**
     * Set the icon of the button
     *
     * @param img icon to set
     * @param btn button to set the icon
     */
    public void setButtonIcons(Image img, Button btn) {
        ImageView imgViewEdit = new ImageView(img);
        // The following lines allow the image to fit the size of the button
        imgViewEdit.setPreserveRatio(true);
        imgViewEdit.fitWidthProperty().bind(btn.widthProperty());
        imgViewEdit.fitHeightProperty().bind(btn.heightProperty());
        btn.setGraphic(imgViewEdit);
    }
}
