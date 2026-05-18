package security.example.security.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class DemoController {
	@GetMapping("/hi")
	public String hi() {
		return "HI FROM SPRING BOOT";
	}
	@GetMapping("/hello")
	public String hello() {
		return "HELLO FROM SPRING BOOT";
	}
	@PostMapping("/ola")
	public String ola() {
		return "OLA FROM SPRING BOOT";
	}
	@GetMapping("/csrf-token")
	public Map<String, String> csrfToken(HttpServletRequest request) {
	    CsrfToken token = (CsrfToken) request.getAttribute(CsrfToken.class.getName());

	    Map<String, String> response = new HashMap<>();
	    response.put("headerName", token.getHeaderName());
	    response.put("parameterName", token.getParameterName());
	    response.put("token", token.getToken());
	    return response;
	}
	// localhost:8080/csrf-token
	// localhost:8080/ola
}
/*
 * 
 * package security.example.security.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // PUBLIC endpoint - no login needed
    @GetMapping("/hello")
    public String hello() {
        return "HELLO FROM SPRING BOOT - PUBLIC";
    }

    // Another public endpoint - useful for testing permitAll()
    @GetMapping("/open")
    public String open() {
        return "OPEN PAGE - ANYONE CAN ACCESS";
    }

    // PRIVATE endpoint - login required
    @GetMapping("/hi")
    public String hi() {
        return "HI FROM SPRING BOOT - LOGIN REQUIRED";
    }

    // PRIVATE endpoint - login required
    @GetMapping("/profile")
    public String profile() {
        return "PROFILE PAGE - AUTHENTICATED USER ONLY";
    }

    // ROLE-BASED endpoint - only USER role can access
    @GetMapping("/user")
    public String user() {
        return "USER PAGE - ONLY USER ROLE CAN ACCESS";
    }

    // ROLE-BASED endpoint - only ADMIN role can access
    @GetMapping("/admin")
    public String admin() {
        return "ADMIN PAGE - ONLY ADMIN ROLE CAN ACCESS";
    }

    // GET is public according to security config
    @GetMapping("/products")
    public String viewProducts() {
        return "PRODUCT LIST - PUBLIC GET REQUEST";
    }

    // POST requires login according to security config
    @PostMapping("/products")
    public String addProduct() {
        return "PRODUCT ADDED - LOGIN REQUIRED";
    }

    // PUT requires login according to security config
    @PutMapping("/products")
    public String updateProduct() {
        return "PRODUCT UPDATED - LOGIN REQUIRED";
    }

    // DELETE requires ADMIN role according to security config
    @DeleteMapping("/products")
    public String deleteProduct() {
        return "PRODUCT DELETED - ADMIN ONLY";
    }
}
 *
 * */
 