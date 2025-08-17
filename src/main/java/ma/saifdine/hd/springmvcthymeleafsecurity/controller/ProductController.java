package ma.saifdine.hd.springmvcthymeleafsecurity.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.saifdine.hd.springmvcthymeleafsecurity.entities.Product;
import ma.saifdine.hd.springmvcthymeleafsecurity.repositories.CategoryRepository;
import ma.saifdine.hd.springmvcthymeleafsecurity.repositories.ProductRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
public class ProductController {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    @GetMapping("/")
    public String home(Model model){
        List<Product> products = productRepository.findAll();
        model.addAttribute("productList", products);
        return "products";
    }

    @GetMapping("/user/products")
    @PreAuthorize("hasRole('USER')")
    public String listProducts(Model model,@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        List<Product> products ;
        if(keyword.isEmpty()){
            products = productRepository.findAll();
        } else {
            products = productRepository.findByNameContainsIgnoreCase(keyword);
        }
        model.addAttribute("productList", products);
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @GetMapping("/admin/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "new-product";
    }

    @PostMapping("/admin/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String saveProduct(@Valid @ModelAttribute("product") Product product, BindingResult result, Model model) {
        if(result.hasErrors()){
            model.addAttribute("categories", categoryRepository.findAll());
            return "new-product";
        }
        productRepository.save(product);
        return "redirect:/user/products";
    }

    @GetMapping("/admin/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editProductForm(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepository.findAll());
        return "edit-product";
    }

    @PostMapping("/admin/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateProduct(@Valid @ModelAttribute("product") Product product, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "products/edit";
        }
        productRepository.save(product);
        return "redirect:/user/products";
    }


    @PostMapping("/admin/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteProduct(@RequestParam(name = "id") Long id) {
        productRepository.deleteById(id);
        return "redirect:/user/products";
    }

    @GetMapping("/notAuthorized")
    public String notAuthorized(){
        return "notAuthorized";
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "login";
    }


}
