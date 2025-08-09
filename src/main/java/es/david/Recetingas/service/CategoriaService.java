package es.david.Recetingas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import es.david.Recetingas.model.Categoria;
import es.david.Recetingas.repository.CategoriaRepo;

@Service
public class CategoriaService {

	private CategoriaRepo categoriaRepo;

	public CategoriaService(CategoriaRepo categoriaRepo) {
		this.categoriaRepo = categoriaRepo;
	}

	public Categoria crearCategoria(Categoria categoria) {
		if (categoria == null) {
			System.out.println("Categoria no puede ser nula");
		}
		return categoriaRepo.save(categoria);
	}
	
	public List<Categoria> listarCategorias(){
		return categoriaRepo.findAll();
	}
	
	public void eliminarCategoria(Long id) {
		Optional<Categoria> categoriaBuscar = categoriaRepo.findById(id);
		if(categoriaBuscar.isEmpty()) {
			System.out.println("No se ha encontrado categoria con id: " + id);
		}
		 categoriaRepo.deleteById(id);
	}

}
