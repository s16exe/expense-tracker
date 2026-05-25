package in.subramanyachar.expense_tracker_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  // Generates getters, setters, toString, etc.
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse {
    private String token;
}
