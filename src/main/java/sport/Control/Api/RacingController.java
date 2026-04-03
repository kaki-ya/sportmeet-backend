package sport.Control.Api;

import org.springframework.web.bind.annotation.*;
import sport.Control.Servlet.RacingService;
import sport.Model.POJO.Racing;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Racings")
public class RacingController {

    private final RacingService racingService;

    public RacingController(RacingService racingService){
        this.racingService = racingService;
    }

    @GetMapping("/selectRankByEventName")
    public List<Map<String, Object>> selectRankByEventName(
            // 关键：允许不传 name 参数
            @RequestParam(required = false, name = "name") String eventName
    ) {
        // 直接调用 Mapper，XML 中已处理 if 判断
        return racingService.selectRankByEventName(eventName);
    }

    @PostMapping("/UpdateRacingScore")
    public void UpdateRacingScore(@RequestParam Integer id , @RequestParam Integer score){
        racingService.UpdateRacingScore(id , score);
    }

    @PostMapping("/AddRacing")
    public void AddRacing(@RequestBody Racing racing){
        racingService.AddRacing(racing);
    }

    @PostMapping("/DeleteRacing")
    public void DeleteRacing(@RequestParam Integer id){
        racingService.DeleteRacing(id);
    }

    @GetMapping("/getByEventId")
    public List<Racing> getByEventId(Integer eventId) {
        return racingService.getByEventId(eventId);
    }
}
