package config;

import com.sai.Alien;
import com.sai.Computer;
import com.sai.Desktop;
import com.sai.Laptop;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.sai")
public class AppConfig {
//
//    @Bean
////    @Scope("prototype")
//    public Laptop laptop(){
//        return new Laptop();
//    }
//
//    @Bean
//    public Alien alien(@Qualifier("laptop") Computer computer) {
//        return new Alien(computer);
//    }
//    @Bean
////@Primary
//    public Desktop desktop(){
//        return new Desktop();
//    }
}
