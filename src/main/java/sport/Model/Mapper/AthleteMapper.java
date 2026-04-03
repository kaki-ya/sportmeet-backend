package sport.Model.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import sport.Model.POJO.Athlete;

import java.util.List;

@Mapper
public interface AthleteMapper {

    //通过名字查找运动员
    List<Athlete> SelectAthleteIndistinct(String name);

    //显示全部运动员
    List<Athlete> SelectAll();

    //增加运动员
    @Options(keyProperty = "AthleteId" , useGeneratedKeys = true ,keyColumn = "AthleteId")
    void AddAthlete(Athlete athlete);

    //更新运动员
    void UpdateAthlete(Athlete athlete);

    //删除运动员
    void DeleteAthlete(Integer id); //删除AthleteId为id的角色
    void ResetAthleteId();//更新id排序
    void UpdateAutoIncrement();//重新自增id

}
