
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.beans.BeanProperty;

@Configuration
public class AppConfig {
    // Singleton (default)
    @Bean(name="helloworld")
    public HelloWorld getHelloWorld() {
        HelloWorld helloWorld = new HelloWorld();
        helloWorld.setMessage("Hello World!");
        return helloWorld;
    }
    // Prototype (new instance every time)
    @Bean
    @Scope("prototype")
    public Cat cat() {
        Cat cat = new Cat();
        cat.setName("Code");
        return cat;
    }
}