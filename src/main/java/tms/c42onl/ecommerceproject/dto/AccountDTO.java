package tms.c42onl.ecommerceproject.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AccountDTO {

    @NotEmpty
    @NotNull
    @NotBlank
    private String username;

    @NotBlank
    @NotEmpty
    @NotNull
    private String password;
}
