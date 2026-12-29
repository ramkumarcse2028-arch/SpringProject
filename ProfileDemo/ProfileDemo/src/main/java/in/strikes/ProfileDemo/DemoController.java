package in.strikes.ProfileDemo;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/demo")
public class DemoController {

    @Value("${app.welcome.code}")
    private Integer code;

    @Value("${app.welcome.message}")
    private String message;

    @Value("${app.welcome.user}")
    private String user;

    @GetMapping("/welcome")
    public String welcome() {
        System.out.print(user);
        return code + " " + message + " " + user;
    }

}
