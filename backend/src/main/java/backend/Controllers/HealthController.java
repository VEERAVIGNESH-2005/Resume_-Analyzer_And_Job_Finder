package backend.Controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class HealthController {
    
    @GetMapping("/health")
    public String getMethodName() {
        return "Backend Is Running";
    }
    
}
