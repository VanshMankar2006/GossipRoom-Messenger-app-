package in.Shivansh.WhatsApp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Registration {

    private String username;
    private String displayName;
    private String phone;
    private String password;
}
