package deserializationWithGetApi;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//POJO class with lombok

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLombok {
	
	@JsonInclude(Include.NON_NULL)
	private Integer id;
	private String name;
	private String email;
	private String gender;
	private String status;
	

}
