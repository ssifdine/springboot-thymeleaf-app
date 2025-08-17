package ma.saifdine.hd.springmvcthymeleafsecurity;

import ma.saifdine.hd.springmvcthymeleafsecurity.entities.Category;
import ma.saifdine.hd.springmvcthymeleafsecurity.entities.Product;
import ma.saifdine.hd.springmvcthymeleafsecurity.repositories.CategoryRepository;
import ma.saifdine.hd.springmvcthymeleafsecurity.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

//@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
@SpringBootApplication
public class SpringMvcThymeleafSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringMvcThymeleafSecurityApplication.class, args);
    }

    @Bean
    public CommandLineRunner testProductDAO(ProductRepository productRepository, CategoryRepository categoryRepository){
        return args -> {
            // Création de catégories par défaut
            Category c1 = Category.builder()
                    .name("informatique")
                    .products(null)
                    .build();

            Category c2 = Category.builder()
                    .name("Audio")
                    .products(null)
                    .build();

            categoryRepository.save(c1);
            categoryRepository.save(c2);

            // Création de produits
            Product p1 = Product.builder()
                    .name("Souris Gamer")
                    .price(59.99)
                    .quantity(12)
                    .category(c1)
                    .build();

            Product p2 = Product.builder()
                    .name("Casque Audio")
                    .price(89.99)
                    .quantity(12)
                    .category(c2)
                    .build();
            // Sauvegarde dans la base H2
            productRepository.save(p1);
            productRepository.save(p2);

        };
    }


}
