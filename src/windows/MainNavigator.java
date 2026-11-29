package windows;

public class MainNavigator {
    public MainNavigator() {
        showLogin();
    }

    public void showLogin() {
        new LoginWindow(this);
    }

    public void showGrades() {
        new GradesWindow();
    }

    public void setAction(String actionRoute) {
        // En Java, el operador == compara si dos variables apuntan a la misma
        // referencia en memoria (identidad de objeto), no si contienen los mismos
        // caracteres. Cuando un String viene de entrada dinámica o concatenación,
        // puede ser una instancia distinta en memoria y == devolverá false aunque
        // el texto sea idéntico. Para comparar el contenido de texto siempre se
        // debe usar .equals().
        if ("login".equals(actionRoute)) {
            showLogin();
        } else if ("grades".equals(actionRoute)) {
            showGrades();
        }
    }
}