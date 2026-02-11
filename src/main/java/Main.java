import models.Auto;
import models.User;
import services.UserService;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();

        // 1. СОЗДАЕМ ПОЛЬЗОВАТЕЛЯ
        User user = new User("Masha", 26);
        userService.saveUser(user);

        // 2. СОЗДАЕМ МАШИНЫ И СВЯЗЫВАЕМ
        Auto ferrari = new Auto("Ferrari", "red");
        user.addAuto(ferrari);              // setUser + add в список
        userService.saveAuto(ferrari);      // Сохраняем УЖЕ С user_id!

        Auto ford = new Auto("Ford", "black");
        user.addAuto(ford);                 // setUser + add в список
        userService.saveAuto(ford);         // Сохраняем УЖЕ С user_id!

        // 3. ОБНОВЛЯЕМ ПОЛЬЗОВАТЕЛЯ (НЕ ОБЯЗАТЕЛЬНО, НО НЕ ВРЕДИТ)
        userService.updateUser(user);

        // 4. МЕНЯЕМ ИМЯ
        user.setName("Sasha");
        userService.updateUser(user);

        // 5. ПРОВЕРЯЕМ
        System.out.println("Все пользователи:");
        userService.findAllUsers().forEach(u -> {
            System.out.println(u);
            u.getAutos().forEach(a -> System.out.println("  " + a));
        });

        // 6. УДАЛЯЕМ
        userService.deleteUser(user);
    }
}