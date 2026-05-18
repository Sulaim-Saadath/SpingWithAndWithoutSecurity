package security.example.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	@GetMapping("/hi")
	public String hi() {
		return "HI FROM SPRING BOOT";
	}
	@PostMapping("/hello")
	public String hello() {
		return "HELLO FROM SPRING BOOT";
	}
}
// localhost:8080/hi