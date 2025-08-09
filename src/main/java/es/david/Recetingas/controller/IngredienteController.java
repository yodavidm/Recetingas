package es.david.Recetingas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.david.Recetingas.model.Ingrediente;
import es.david.Recetingas.service.IngredienteService;

@RestController
@RequestMapping("api")
public class IngredienteController {
	
	private IngredienteService ingredienteService;
	
	public IngredienteController(IngredienteService ingredienteService) {
		  this.ingredienteService = ingredienteService;
	}
	
	@GetMapping("/ingredientes")
	public List<Ingrediente> listarIngredientes(){
		return ingredienteService.listarIngredientes();
	}
	
	@GetMapping("/ingredientes/{nombre}")
	public Optional<Ingrediente> getIngredientePorNombre(@PathVariable String nombre){
		return ingredienteService.buscarPorNombre(nombre);
	}

}
