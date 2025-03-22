package net.genai.ecommerce.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
@RestController
@CrossOrigin(origins = { "http://localhost:4200/", "http://localhost:4300/", "http://dashboard.genai-test.site",
"http://genai-test.site" })
public class VersionController {

	@Value("${jar.version}")
	private String version;	
	
	private final Environment env;

    public VersionController(Environment env) {
        this.env = env;
    }
    
	@GetMapping("/ecommerce-version")
	public String sayHello() {
		System.out.println("🚀 Active Profiles: " + Arrays.toString(env.getActiveProfiles()));
        System.out.println("🔹 jar.version: " + version);
        return "Version: " + version;
	}

	@GetMapping("/home")
	public String getMethodName() {
		return "hello";
	}

}
