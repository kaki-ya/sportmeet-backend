package sport.Control.Api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sport.Control.Servlet.EventService;
import sport.Model.POJO.Event;

import java.util.List;

@RestController
@RequestMapping("/Events")
public class EventController {

    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService){
        this.eventService = eventService;
    }

    @GetMapping("/SearchEventIndistinct")
    public List<Event> searchEventIndistinct(@RequestParam String name){
        return eventService.SelectEventIndistinct(name);
    }

    @GetMapping("/SearchAll")
    public List<Event> searchAll(){
        return eventService.SelectAll();
    }

    @PostMapping("/AddEvent")
    public void AddEvent(@RequestBody Event event){
        eventService.AddEvent(event);
    }

    @PostMapping("/UpdateEvent")
    public void UpdateEvent(@RequestBody Event event){
        eventService.UpdateEvent(event);
    }

    @PostMapping("/DeleteEvent")
    public void DeleteEvent(@RequestBody Event event){
        eventService.DeleteEvent(event.getEventId());
    }
}
