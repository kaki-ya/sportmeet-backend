package sport.Control.Servlet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sport.Model.Mapper.TeamMapper;
import sport.Model.POJO.Athlete;
import sport.Model.POJO.Team;

import java.util.List;
import java.util.Map;

@Service
public class TeamService {
    public final TeamMapper teamMapper;

    @Autowired
    public TeamService(TeamMapper teamMapper){
        this.teamMapper = teamMapper;
    }

    public void DeleteTeam(Integer id){
        teamMapper.DeleteTeam(id);
        teamMapper.ResetTeamId();
        teamMapper.UpdateAutoIncrementTeam();
    }

    public void AddTeam(Team team){
        teamMapper.AddTeam(team);
    }

    public List<Team> SearchAll(){
        return teamMapper.selectAll();
    }

    // 实时队伍排名
    public List<Map<String, Object>> getRealTimeTeamRank() {
        return teamMapper.getRealTimeTeamRank();
    }

    public List<Athlete> getAthletesByTeamId(Integer teamId) {
        return teamMapper.getAthletesByTeamId(teamId);
    }
}
