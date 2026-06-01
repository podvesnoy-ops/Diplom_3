package praktikum.model;

public class AuthRequest {
    private final String email;
    private final String password;
    private final String name;

    //Конструктор (все поля)
    public AuthRequest(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    //Конструктор (без имени)
    public AuthRequest(String email, String password) {
        this.email = email;
        this.password = password;
        this.name = null;
    }

}