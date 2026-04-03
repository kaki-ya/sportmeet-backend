package sport.Control.Servlet;

import org.springframework.stereotype.Service;
import sport.Model.Mapper.EventMapper;
import sport.Model.POJO.Event;

import java.util.List;

@Service
public class EventService {
    private final EventMapper eventMapper;

    // 构造器注入
    public EventService(EventMapper eventMapper){
        this.eventMapper = eventMapper;
    }

    public List<Event> SelectEventIndistinct(String name){
        return eventMapper.SelectEventIndistinct(name);
    }

    public List<Event> SelectAll(){
        return eventMapper.SelectAll();
    }

    public void AddEvent(Event event){
        eventMapper.addEvent(event);
    }

    public void UpdateEvent(Event event){
        eventMapper.UpdateEvent(event);
    }

    public void DeleteEvent(Integer id){
        eventMapper.DeleteEvent(id);
        eventMapper.ResetEventId();
        eventMapper.UpdateAutoIncrementEvent();
    }
}
