package sport.Model.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import sport.Model.POJO.Racing;

import java.util.List;
import java.util.Map;

@Mapper
public interface RacingMapper {


    //新增记录
    @Options(keyProperty = "RecodeId" , useGeneratedKeys = true , keyColumn = "RecodeId")
    void AddRacing(Racing racing);

    // 新增分数
    void UpdateRacingScore(Integer id , Integer score);

    // 删除记录
    void DeleteRacing(Integer id);
    void ResetRacingId();
    void UpdateAutoIncrementRacing();

    // 查询指定项目的选手排名(通过项目名)
    List<Map<String, Object>> selectRankByEventName(String eventName);

    List<Racing> getByEventId(Integer eventId);

}
