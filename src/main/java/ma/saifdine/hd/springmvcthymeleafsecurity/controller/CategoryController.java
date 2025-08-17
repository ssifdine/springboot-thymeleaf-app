package ma.saifdine.hd.springmvcthymeleafsecurity.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.saifdine.hd.springmvcthymeleafsecurity.entities.Category;
import ma.saifdine.hd.springmvcthymeleafsecurity.repositories.CategoryRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@AllArgsConstructor
public class CategoryController {
    private CategoryRepository categoryRepository;

    @GetMapping("/admin/categories")
    @PreAuthorize("hasRole('ADMIN')")
    public String listCategories(Model model, @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        List<Category> categories;
        if (keyword.isEmpty()) {
            categories = categoryRepository.findAll();
        } else {
            categories = categoryRepository.findByNameContainsIgnoreCase(keyword);
        }
        model.addAttribute("categoryList", categories);
        model.addAttribute("keyword", keyword);
        return "categories/list";
    }

    @GetMapping("/admin/categories/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/add";
    }

    @PostMapping("/admin/categories/save")
    @PreAuthorize("hasRole('ADMIN')")
    public String saveCategory(@Valid @ModelAttribute("category") Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "categories/add";
        }
        categoryRepository.save(category);
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin/categories/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditCategoryForm(@PathVariable Long id, Model model) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
        model.addAttribute("category", category);
        return "categories/edit";
    }

    @PostMapping("/admin/categories/update")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateCategory(@Valid @ModelAttribute("category") Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "categories/edit";
        }
        categoryRepository.save(category);
        return "redirect:/admin/categories";
    }

    @PostMapping("/admin/categories/delete")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCategory(@RequestParam(name = "id") Long id, RedirectAttributes redirectAttributes) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
        // Vérifier s'il y a des produits associés
        if (category.getProducts() != null && !category.getProducts().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Impossible de supprimer la catégorie car elle contient encore des produits !");
            return "redirect:/admin/categories";
        }
        categoryRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Catégorie supprimée avec succès.");
        return "redirect:/admin/categories";
    }
}