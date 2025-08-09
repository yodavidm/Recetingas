package es.david.Recetingas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import es.david.Recetingas.model.Ingrediente;

@Repository
public interface IngredienteRepo extends JpaRepository<Ingrediente, Long>{
	
	 Optional<Ingrediente> findByNombre(String nombre);

}
