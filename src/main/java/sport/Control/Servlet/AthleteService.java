package sport.Control.Servlet;

import org.springframework.stereotype.Service;
import sport.Model.Mapper.AthleteMapper;
import sport.Model.POJO.Athlete;

import java.util.List;

@Service
public class AthleteService {

    private final AthleteMapper athleteMapper;

    public AthleteService(AthleteMapper athleteMapper){
        this.athleteMapper = athleteMapper;
    }


    public List<Athlete> SelectAthleteIndistinct(String name){
        return athleteMapper.SelectAthleteIndistinct(name);
    }

    public List<Athlete> SelectAll(){
        return athleteMapper.SelectAll();
    }

    public void AddAthlete(Athlete athlete){
        athleteMapper.AddAthlete(athlete);
    }

    public void UpdateAthlete(Athlete athlete){
        athleteMapper.UpdateAthlete(athlete);
    }

    public void DeleteAthlete(Integer id){
        athleteMapper.DeleteAthlete(id);
        athleteMapper.ResetAthleteId();
        athleteMapper.UpdateAutoIncrement();
    }
}
