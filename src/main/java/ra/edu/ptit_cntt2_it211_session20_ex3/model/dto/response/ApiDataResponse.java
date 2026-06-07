package ra.edu.ptit_cntt2_it211_session20_ex3.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiDataResponse<T> {
    private Boolean status;
    private String message;
    private T data;
    private Object error;
    private HttpStatus httpStatus;
}
