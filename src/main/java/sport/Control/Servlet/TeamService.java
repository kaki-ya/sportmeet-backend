package sport.Control.Servlet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sport.Model.Mapper.TeamMapper;
import sport.Model.POJO.Team;

import java.util.List;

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
}
