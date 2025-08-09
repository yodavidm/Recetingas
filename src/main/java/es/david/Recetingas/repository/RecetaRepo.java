package es.david.Recetingas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.david.Recetingas.model.Categoria;
import es.david.Recetingas.model.Receta;

@Repository
public interface RecetaRepo extends JpaRepository<Receta, Long>{

}

