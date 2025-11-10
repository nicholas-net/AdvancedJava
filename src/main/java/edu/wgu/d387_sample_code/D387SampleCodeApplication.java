package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.translations.WelcomeMessage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Locale;
import java.lang.Thread;



@SpringBootApplication
public class D387SampleCodeApplication {

    public static void main(String[] args) {
        SpringApplication.run(D387SampleCodeApplication.class, args);

        List<Locale> locales = List.of(Locale.US, Locale.CANADA_FRENCH);
        // For each locale object, create a new thread, wrap the locale in the thread and start it
        locales.stream().forEach(locale -> {
            WelcomeMessage welcome = new WelcomeMessage(locale);

            Thread thread = new Thread(welcome);

            thread.start();
        });

    }
}

