package br.com.myplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.myplanner.model.habito.RegistroHabito;

@Repository
public interface RegistroHabitoRepository extends JpaRepository<RegistroHabito, Long> {

}
