package web.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.dto.UserDto;
import web.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getAllUsers(Model model,
                              @RequestParam(required = false) String error) {
        List<UserDto> users = userService.getAllUsers();
        model.addAttribute("users", users);

        if (error != null) {
            switch (error) {
                case "emptyFields":
                    model.addAttribute("errorMessage", "Все поля должны быть заполнены!");
                    break;
                case "userNotFound":
                    model.addAttribute("errorMessage", "Пользователь не найден!");
                    break;
            }
        }

        return "users";
    }

    @PostMapping("/save")
    public String saveUser(@RequestParam String username,
                           @RequestParam String lastName,
                           @RequestParam String email,
                           @RequestParam String password) {
        if (username.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "redirect:/users?error=emptyFields";
        }
        userService.saveUser(new UserDto(null, username, lastName, email, password));
        return "redirect:/users";
    }

    // Используем отдельный метод для обновления
    @PostMapping("/update")
    public String updateUser(@RequestParam Long id,
                             @RequestParam String username,
                             @RequestParam String lastName,
                             @RequestParam String email,
                             @RequestParam String password) {
        if (username.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            return "redirect:/users?error=emptyFields";
        }

        userService.updateUser(new UserDto(id, username, lastName, email, password));
        return "redirect:/users";
    }


    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

}