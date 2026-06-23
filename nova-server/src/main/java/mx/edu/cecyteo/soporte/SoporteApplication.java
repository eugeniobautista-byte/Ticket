package mx.edu.cecyteo.soporte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.convert.Jsr310Converters;
import org.springframework.data.jpa.convert.threeten.Jsr310JpaConverters;

@SpringBootApplication
@EntityScan(basePackageClasses = {
        SoporteApplication.class,
        Jsr310JpaConverters.class
})
public class SoporteApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoporteApplication.class, args);
    }

}
