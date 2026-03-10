package br.com.myplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.myplanner.model.meta.Metas;

@Repository
public interface MetasRepository extends JpaRepository<Metas, Long> {

}
