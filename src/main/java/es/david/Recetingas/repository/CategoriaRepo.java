package es.david.Recetingas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.david.Recetingas.model.Categoria;

@Repository
public interface CategoriaRepo extends JpaRepository<Categoria, Long>{

}
