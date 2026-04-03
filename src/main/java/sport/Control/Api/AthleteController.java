package sport.Control.Api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sport.Control.Servlet.AthleteService;
import sport.Model.POJO.Athlete;

import java.util.List;

@RestController
@RequestMapping("/Athlete")
public class AthleteController {

    private final AthleteService athleteService;

    @Autowired
    public AthleteController(AthleteService athleteService){
        this.athleteService = athleteService;
    }

    @GetMapping("/SearchAthleteIndistinct")
    public List<Athlete> searchAthleteIndistinct(@RequestParam String name){
        return athleteService.SelectAthleteIndistinct(name);
    }

    @GetMapping("/SearchAll")
    public List<Athlete> searchAll(){
        return athleteService.SelectAll();
    }

    @PostMapping("/AddAthlete")
    public void AddAthlete(@RequestBody Athlete athlete){
        athleteService.AddAthlete(athlete);
    }

    @PostMapping("/UpdateAthlete")
    public void UpdateAthlete(@RequestBody Athlete athlete){
        athleteService.UpdateAthlete(athlete);
    }

    @PostMapping("/DeleteAthlete")
    public void DeleteAthlete(@RequestBody Athlete athlete){
        athleteService.DeleteAthlete(athlete.getAthleteId());
    }
}
