package br.edu.ifsul.gestaoiot.sensor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface SensorRepository extends JpaRepository<Sensor, Integer> {
 Page<Sensor> findAllByAtivoTrue(Pageable paginacao);
}
