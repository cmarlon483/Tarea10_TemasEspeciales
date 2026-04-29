package mx.unam.aragon.ico.te.restsmartphone.repository;

import mx.unam.aragon.ico.te.restsmartphone.model.Smartphone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmartphoneInterface extends JpaRepository<Smartphone, Long> {
    // Aquí no necesitas escribir nada más, JpaRepository ya te da el save y findAll
}