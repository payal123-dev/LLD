package Order;

import java.util.List;

public class UserController {

    List<User> userList;

    public UserController(List<User> userList) {
        this.userList = userList;
    }

    public void addUser(User user)
    {
        userList.add(user);
    }

    public void removeUser(User user)
    {
        userList.remove(user);
    }

    public User getUser(int id)
    {
        return userList.stream().filter(u->u.userId==id).findFirst().orElse(null);
    }
}
