package configs.restController;

import configs.model.User;
import configs.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAll(){
        return userService.findAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        userService.delete(id);
    }

    @GetMapping("/{id}")
    public User findById(@PathVariable Long id){
        return userService.findById(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id,
                       @RequestBody User user,
                       @RequestParam(required = false) List<Long> roleIds){
        user.setId(id);
        userService.updateWithRoles(user, roleIds);
    }

    @PostMapping
    public void create(@RequestBody User user,
                       @RequestParam(required = false) List<Long> roleIds){
        userService.saveWithRoles(user, roleIds);
    }


}
