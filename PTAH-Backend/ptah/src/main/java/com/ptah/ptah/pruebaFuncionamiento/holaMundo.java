package com.ptah.ptah.pruebaFuncionamiento;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/holaMundo")
public class holaMundo {
	
	@GetMapping("/prueba1")
	public String holaMundoFuncion() {
		return "hola desde el administrador de tareas PTAH";
	}
	
}
