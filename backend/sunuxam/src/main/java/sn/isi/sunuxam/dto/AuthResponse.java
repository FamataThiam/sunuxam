package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String role;
}
