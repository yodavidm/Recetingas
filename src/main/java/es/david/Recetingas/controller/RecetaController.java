package es.david.Recetingas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.david.Recetingas.model.Receta;
import es.david.Recetingas.service.RecetaService;

@RestController
@RequestMapping("api")
public class RecetaController {

	private RecetaService recetaService;

	public RecetaController(RecetaService recetaService) {
		this.recetaService = recetaService;
	}

	@GetMapping("/recetas")
	public ResponseEntity<List<Receta>> getRecetas() {
	    List<Receta> recetas = recetaService.listarRecetas();
	    return ResponseEntity.ok(recetas); // 200 OK con la lista (vacía o no)
	}

	@PostMapping("/recetas/crear")
	public ResponseEntity<Receta> crearReceta(@RequestBody Receta receta) {
	    Receta creada = recetaService.crearReceta(receta);
	    return ResponseEntity
	            .status(HttpStatus.CREATED) // 201 Created
	            .body(creada);
	}

	@PutMapping("/recetas/editar/{id}")
	public ResponseEntity<Receta> editarReceta(@PathVariable("id") Long id, @RequestBody Receta receta) {

	    Optional<Receta> actualizada = recetaService.editarReceta(id, receta);
		
	    return actualizada.map(ResponseEntity::ok) // 200 + JSON de la receta
                .orElseGet(() -> ResponseEntity.notFound().build()); // 404
	}
}
