package sport.Control.Api;

import org.springframework.web.bind.annotation.*;
import sport.Control.Servlet.UserService;
import sport.Model.POJO.User;

import java.util.List;

@RestController
@RequestMapping("/User")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 查询所有用户
    @GetMapping("/selectAllUser")
    public List<User> selectAllUser() {
        return userService.searchAllUser();
    }

    // 新增用户
    @PostMapping("/addUser")
    public String addUser(@RequestBody User user) {
        userService.Register(user);
        return "添加成功";
    }

    // 修改用户
    @PutMapping("/updateUser")
    public String updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return "修改成功";
    }

    // 删除用户
    @PostMapping("/deleteUser")
    public String deleteUser(@RequestBody User user) {
        userService.deleteUser(user.getUserId());
        return "删除成功";
    }

    // 登录
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String passwd , @RequestParam String role) {
        boolean result = userService.Login(username, passwd , role);
        return result ? "登录成功" : "用户名或密码错误";
    }

    // 注册
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        boolean result = userService.Register(user);
        return result ? "注册成功" : "用户名已存在";
    }
}
