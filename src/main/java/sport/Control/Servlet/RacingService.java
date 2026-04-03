package sport.Control.Servlet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sport.Model.Mapper.RacingMapper;
import sport.Model.POJO.Racing;

import java.util.List;
import java.util.Map;

@Service
public class RacingService {
    private final RacingMapper racingMapper;

    @Autowired
    public RacingService(RacingMapper racingMapper){
        this.racingMapper = racingMapper;
    }

    public List<Map<String, Object>> selectRankByEventName(String name){
        return racingMapper.selectRankByEventName(name);
    }

    public void UpdateRacingScore(Integer id , Integer score){
        racingMapper.UpdateRacingScore(id , score);
    }

    public void AddRacing(Racing racing){
        racingMapper.AddRacing(racing);
    }

    public void DeleteRacing(Integer id){
        racingMapper.DeleteRacing(id);
        racingMapper.ResetRacingId();
        racingMapper.UpdateAutoIncrementRacing();
    }

    public List<Racing> getByEventId(Integer eventId) {
        return racingMapper.getByEventId(eventId);
    }
}
