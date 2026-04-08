package sport.Model.Mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import sport.Model.POJO.Athlete;
import sport.Model.POJO.Team;

import java.util.List;
import java.util.Map;

@Mapper
public interface TeamMapper {

    @Options(keyProperty = "TeamId" , useGeneratedKeys = true , keyColumn = "TeamId")
    void AddTeam(Team team);

    void DeleteTeam(Integer id);
    void ResetTeamId();
    void UpdateAutoIncrementTeam();

    List<Team> selectAll();

    List<Map<String, Object>> getRealTimeTeamRank();

    List<Athlete> getAthletesByTeamId(Integer teamId);
}
