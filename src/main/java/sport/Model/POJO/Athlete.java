package sport.Model.POJO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// Lombok 快速创建
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Athlete {
        private Integer athleteId;
        private String athleteName;
        private String athleteGender;
        private Integer teamID;
        private String athletePhoto;

}
