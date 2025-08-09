package es.david.Recetingas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import es.david.Recetingas.model.Ingrediente;
import es.david.Recetingas.repository.IngredienteRepo;

@Service
public class IngredienteService {

	private IngredienteRepo ingredienteRepo;

	public IngredienteService(IngredienteRepo ingredienteRepo) {
		this.ingredienteRepo = ingredienteRepo;
	}

	public Ingrediente crearCategoria(Ingrediente ingrediente) {
		if (ingrediente == null) {
			System.out.println("Categoria no puede ser nula");
		}
		return ingredienteRepo.save(ingrediente);
	}
	
	public List<Ingrediente> listarIngredientes(){
		return ingredienteRepo.findAll();
	}
	
	public void eliminarIngrediente(Long id) {
		Optional<Ingrediente> ingredienteBuscar = ingredienteRepo.findById(id);
		if(ingredienteRepo==null) {
			System.out.println("No se ha encontrado categoria con id: " + id);
		}
		ingredienteRepo.deleteById(id);
	}
	
	public Optional<Ingrediente> buscarPorNombre(String nombre) {
		Optional<Ingrediente> encontrado = ingredienteRepo.findByNombre(nombre);
		if(encontrado.isEmpty()) {
			System.out.println("Ingrediente no encontrado");
			 return Optional.empty();
		}
		return encontrado;
	}
}
