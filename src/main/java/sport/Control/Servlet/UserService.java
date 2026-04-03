package sport.Control.Servlet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sport.Model.Mapper.UserMapper;
import sport.Model.POJO.User;

import java.util.List;

@Service
public class UserService {
    private final UserMapper userMapper;

    @Autowired
    public UserService(UserMapper userMapper){
        this.userMapper = userMapper;
    }

    public void deleteUser(Integer id){
        userMapper.deleteUser(id);
        userMapper.ResetUserId();
        userMapper.UpdateAutoIncrementUser();
    }

    public List<User> searchAllUser(){
        return userMapper.selectAllUser();
    }

    public void updateUser(User user){
        userMapper.updateUser(user);
    }

    public boolean Login(String username , String passwd , String role){
        return userMapper.Login(username , passwd , role);
    }

    public boolean Register(User user){
        boolean exists = userMapper.Register(user);
        if (!exists) {
            userMapper.addUser(user);
            return true;
        }
        return false;
    }
}
