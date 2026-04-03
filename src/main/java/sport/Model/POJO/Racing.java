package sport.Model.POJO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Racing {
    private Integer recordID;
    private Integer athleteID;
    private Integer eventID;
    private Integer score;
}
