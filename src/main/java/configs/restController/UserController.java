package configs.restController;

import configs.model.User;
import configs.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/user")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/my")
    public User myAccount(Authentication authentication){
        return userService.findByUsername(authentication.getName());
    }
}
