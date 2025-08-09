package es.david.Recetingas.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import es.david.Recetingas.model.Ingrediente;
import es.david.Recetingas.model.Receta;
import es.david.Recetingas.repository.RecetaRepo;

@Service
public class RecetaService {
	
	private RecetaRepo recetaRepo;

	public RecetaService(RecetaRepo recetaRepo) {
		  this.recetaRepo = recetaRepo;
	}

	public Receta crearReceta(Receta receta) {
	    if (receta == null) {
	        throw new IllegalArgumentException("La receta no puede ser nula");
	    }

	    List<Ingrediente> ingredientes = receta.getIngredientes();

	    // Comprobación de ingredientes duplicados
	    Set<Long> idsUnicos = new HashSet<>();
	    for (Ingrediente ingrediente : ingredientes) {
	        if (!idsUnicos.add(ingrediente.getId())) {
	            throw new IllegalArgumentException("No puedes repetir el ingrediente con id: " + ingrediente.getId());
	        }
	    }

	    return recetaRepo.save(receta);
	}

	
	public List<Receta> listarRecetas(){
		return recetaRepo.findAll();
	}
	
	public void eliminarRecetaa(Long id) {
		Optional<Receta> recetaBuscar = recetaRepo.findById(id);
		if(recetaBuscar==null) {
			System.out.println("No se ha encontrado receta con id: " + id);
		}
		recetaRepo.deleteById(id);
	}
	
	public Optional<Receta> editarReceta(Long id, Receta receta){
		Optional<Receta> buscada = recetaRepo.findById(id);
		if(buscada.isEmpty()) {
			System.out.println("Receta con id " + id + " no encontrada");
			 return Optional.empty();
		}
		
		Receta encontrada = buscada.get();
		encontrada.setNombre(receta.getNombre());
		encontrada.setCategoria(receta.getCategoria());
		encontrada.setIngredientes(receta.getIngredientes());
		
	    Receta guardada = recetaRepo.save(encontrada);

	    return Optional.of(guardada);
	}
}
