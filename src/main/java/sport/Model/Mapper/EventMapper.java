package sport.Model.Mapper;

import org.apache.ibatis.annotations.Options;
import sport.Model.POJO.Event;
import java.util.List;

public interface EventMapper {

    // 通过项目名字查找事件
    List<Event> SelectEventIndistinct(String name);

    // 展示全部事件
    List<Event> SelectAll();

    //添加事件
    @Options(keyProperty = "EventId" , useGeneratedKeys = true , keyColumn = "EventId")
    void addEvent(Event event);

    // 更新事件信息
    void UpdateEvent(Event event);

    // 删除事件
    void DeleteEvent(Integer id);  // 删除EventId为id的事件
    void ResetEventId();  //更新id排序
    void UpdateAutoIncrementEvent();  //重新自增id
}
