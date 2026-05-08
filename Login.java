// Archivo: Login.java
public class Login {
    private final String USER_DB = "admin";
    private final String PASS_DB = "12345";

    public boolean validar(String usuario, String password) {
        return USER_DB.equals(usuario) && PASS_DB.equals(password);
    }
}