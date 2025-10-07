package Jason.u5_w1_d1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5W1D1Application {
    public static void main(String[] args) {
            // 1. Inizializza Spring usando la classe di configurazione
            ApplicationContext context = new AnnotationConfigApplicationContext(MenuConfig.class);

            // 2. Richiama Bean Menu
            menu menu = context.getBean(menu.class);

            // 3. Stampa menù
            menu.printMenu();
        }
    }
