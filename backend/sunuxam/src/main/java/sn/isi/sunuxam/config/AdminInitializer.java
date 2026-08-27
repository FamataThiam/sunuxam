package sn.isi.sunuxam.config;

import sn.isi.sunuxam.entity.Utilisateur;
import sn.isi.sunuxam.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String adminEmail = "admin@sunuxam.sn";

        if (!utilisateurRepository.existsByEmail(adminEmail)) {
            Utilisateur admin = new Utilisateur();
            admin.setNom("Admin");
            admin.setPrenom("SunuXam");
            admin.setEmail(adminEmail);
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(Utilisateur.Role.ADMIN);
            admin.setDateCreation(LocalDateTime.now());

            utilisateurRepository.save(admin);

            System.out.println(" Compte admin créé : " + adminEmail + " / admin123");
        }
    }
}