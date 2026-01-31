package Controller;

import Service.UserService;
import entity.UserDO;

public class UserController {

    UserService userService;

    public UserController() {
        this.userService = new UserService();
    }

    public UserDO addUser(UserDO userDo)
    {
        return userService.addUser(userDo);
    }

    public UserDO getUser(int userId)
    {
        return userService.getUser(userId);
    }
}
