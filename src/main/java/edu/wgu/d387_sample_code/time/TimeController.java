package edu.wgu.d387_sample_code.time;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin("http://localhost:4200")
@RestController
public class TimeController {

    @GetMapping("/presentation")

    public ResponseEntity<String> timePresentation() {
        String convertedTimes = "Join us for an online live presentation held at the London Hotel at " + TimeConversion.convertTime();
        return new ResponseEntity<>(convertedTimes, HttpStatus.OK);
    }
}
