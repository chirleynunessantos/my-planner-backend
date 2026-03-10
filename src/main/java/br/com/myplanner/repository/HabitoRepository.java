package br.com.myplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.myplanner.model.habito.Habito;
@Repository
public interface HabitoRepository extends JpaRepository<Habito, Long>{

}
