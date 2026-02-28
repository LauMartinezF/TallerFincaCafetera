package co.uniquindio.edu.repo;


import co.uniquindio.edu.models.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VariedadCafeRepo extends JpaRepository<VariedadCafe,Long> {
}