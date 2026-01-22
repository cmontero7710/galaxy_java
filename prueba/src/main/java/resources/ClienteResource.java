package resources;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/clientes")  
public class ClienteResource {
	

	@GetMapping("/hello")
	public String hello() {
		return "Hola como estas";
	}

	
}