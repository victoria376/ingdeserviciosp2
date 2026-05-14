package ingdeservicios.ingdeserviciosp2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroDao_mvzc0002 extends JpaRepository<RegistroParking_mvzc0002, Integer> {
    RegistroParking_mvzc0002 findTopByMatriculaAndEntradaOrderByHoraDesc(String matricula, boolean entrada);
}