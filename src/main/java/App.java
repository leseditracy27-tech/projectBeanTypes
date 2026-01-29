
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        // HelloWorld beans (singleton)
        HelloWorld hw1 = context.getBean(HelloWorld.class);
        HelloWorld hw2 = (HelloWorld) context.getBean(HelloWorld.class);

        System.out.println("HelloWorld same instance? " + (hw1 == hw2));
        // expected: true
        // Cat beans (prototype)
        Cat cat1 = (Cat) context.getBean( "cat");
        Cat cat2 = (Cat) context.getBean("cat");

        System.out.println("Cat same instance?" + (cat1 == cat2));
        // expected: false
    }
}