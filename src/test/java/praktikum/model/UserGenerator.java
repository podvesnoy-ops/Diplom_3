package praktikum.model;

public class UserGenerator {
    private static final String VALID_PASSWORD = "superPassword123";
    private static final String SHORT_PASSWORD = "12345";

    //Создание пользователя
    public static praktikum.model.User getValidUser() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        return praktikum.model.User.builder()
                .email("test_" + timestamp + "@mail.ru")
                .password(VALID_PASSWORD)
                .name("TestUser_" + timestamp)
                .build();
    }

    // Создание пользователя с коротким паролем (менее 6 символов).

    public static praktikum.model.User getShortPasswordUser() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        return User.builder()
                .email("test_short_" + timestamp + "@mail.ru")
                .password(SHORT_PASSWORD)
                .name("TestUser")
                .build();
    }
}