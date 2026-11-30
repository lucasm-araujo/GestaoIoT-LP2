package br.edu.ifsul.gestaoiot.atuador;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface AtuadorRepository extends JpaRepository<Atuador, Integer> {
 Page<Atuador> findAllByAtivoTrue(Pageable paginacao);
}
