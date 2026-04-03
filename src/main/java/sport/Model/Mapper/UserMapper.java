package sport.Model.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import sport.Model.POJO.User;

import java.util.List;

@Mapper
public interface UserMapper{

    @Options( keyProperty = "UserId" , useGeneratedKeys = true, keyColumn = "UserId")
    void addUser(User user);

    void deleteUser(Integer id);
    void ResetUserId();
    void UpdateAutoIncrementUser();

    List<User> selectAllUser();

    void updateUser(User user);

    boolean Login(String username , String passwd , String role);

    boolean Register(User user);
}
