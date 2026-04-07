package sport.Model.POJO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Racing {
    private Integer recordId;
    private Integer athleteId;
    private Integer eventId;
    private Integer score;
}
