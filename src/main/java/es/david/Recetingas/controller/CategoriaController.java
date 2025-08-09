package es.david.Recetingas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.david.Recetingas.model.Categoria;
import es.david.Recetingas.service.CategoriaService;

@RestController
@RequestMapping("api")
public class CategoriaController {
	
	private CategoriaService categoriaService;
	
	public CategoriaController(CategoriaService categoriaService) {
		this.categoriaService = categoriaService;
	}
	
	@GetMapping("/categorias")
	public List<Categoria> verCategorias(){
		return categoriaService.listarCategorias();
	}
	
	@PostMapping("/categorias/crear")
	public Categoria crearCategoria(@RequestBody Categoria categoria) {
		return categoriaService.crearCategoria(categoria);
	}

}
