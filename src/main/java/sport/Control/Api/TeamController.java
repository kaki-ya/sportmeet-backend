package sport.Control.Api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sport.Control.Servlet.TeamService;
import sport.Model.POJO.Athlete;
import sport.Model.POJO.Team;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Teams")
public class TeamController {
    private final TeamService teamService;

    @Autowired
    public TeamController(TeamService teamService){
        this.teamService = teamService;
    }

    @GetMapping("/SearchAllTeam")
    public List<Team>  SearchAllTeam(){
        return teamService.SearchAll();
    }

    @PostMapping("/AddTeam")
    public void AddTeam(@RequestBody Team team){
        teamService.AddTeam(team);
    }

    @PostMapping("/DeleteTeam")
    public void DeleteTeam(@RequestBody Team team){
        teamService.DeleteTeam(team.getTeamId());
    }

    @GetMapping("/getRealTimeTeamRank")
    public List<Map<String, Object>> getRealTimeTeamRank() {
        return teamService.getRealTimeTeamRank();
    }

    @GetMapping("/getAthletesByTeamId/{teamId}")
    public List<Athlete> getAthletesByTeamId(@PathVariable Integer teamId) {
        return teamService.getAthletesByTeamId(teamId);
    }

}
