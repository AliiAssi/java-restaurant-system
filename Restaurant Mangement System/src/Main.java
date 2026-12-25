import Model.UserModelFromDataBase;
import Controller.AuthController;
import View.auth.SignIn;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SignIn signIn = new SignIn();
            UserModelFromDataBase model = UserModelFromDataBase.getInstance();
            AuthController controller = new AuthController(signIn, model);
        });
    }
}
