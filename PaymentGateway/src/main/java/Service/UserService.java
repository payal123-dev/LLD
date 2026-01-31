package Service;

import entity.User;
import entity.UserDO;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class UserService {
    static List<User> usersList = new ArrayList<>();

    public UserDO addUser(UserDO userDO) {
        // do some validations
        int id=(int) new Random().nextInt(100 - 10) + 10;
        User userObj = new User(id,userDO.getName(),userDO.getMail());
        usersList.add(userObj);
        return convertUserDOToUser(userObj);
    }

    private UserDO convertUserDOToUser(User userObj) {
        UserDO userDO = new UserDO();
        userDO.setName(userObj.getUserName());
        userDO.setMail(userObj.getEmail());
        userDO.setId(userObj.getUserId());
        return userDO;
    }

    public UserDO getUser(int userID) {
        for (User user : usersList) {
            if (user.getUserId() == userID) {
                return convertUserDOToUser(user);
            }
        }
        return null;
    }

}
