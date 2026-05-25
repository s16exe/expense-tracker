package in.subramanyachar.expense_tracker_backend.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data  // Generates getters, setters, toString, etc.
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequest {
    private String username;  // Or 'email' if using email as username
    private String password;  // Raw password from client (verified server-side)
}
