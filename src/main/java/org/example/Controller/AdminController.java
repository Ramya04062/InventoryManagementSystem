package org.example.Controller;

import org.example.Entity.*;
import org.example.Projection.CategoryItemCountProjection;
import org.example.Service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CategoryService categoryService;
    private final ItemService itemService;
    private final SupplierService supplierService;
    private final TransactionService transactionService;
    private final LocationService locationService;
    private final MovementService movementService;

    public AdminController(CategoryService categoryService, ItemService itemService, SupplierService supplierService,
                           TransactionService transactionService, LocationService locationService, MovementService movementService) {
        this.categoryService = categoryService;
        this.itemService = itemService;
        this.supplierService = supplierService;
        this.transactionService = transactionService;
        this.locationService = locationService;
        this.movementService = movementService;
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard"; // Thymeleaf view: templates/admin/dashboard.html
    }

    @GetMapping("/items")
    public String itemsPage(Model model) {
        List<Items> items = itemService.getAllItems();
        List<Category> categories = categoryService.getAllCategories();
        model.addAttribute("items", items);
        model.addAttribute("categories", categories);
        model.addAttribute("itemForm", new Items()); // for the add form
        return "admin/items";  // your Thymeleaf template name
    }

    @PostMapping("/items")
    public String addItem(@ModelAttribute("itemForm") Items item,
                          @RequestParam("category") Long categoryId) {

        // Look up category by id and assign to item
        Category category = categoryService.getCategoryById(categoryId);
        if (category == null) {
            // Handle error: category not found (optional)
            return "redirect:/admin/items?error=categoryNotFound";
        }

        item.setCategory(category);
        itemService.saveItem(item);

        return "redirect:/admin/items";
    }

    @GetMapping("/categories")
    public String categoriesPage(Model model) {
        List<CategoryItemCountProjection> categories = categoryService.getCategoriesWithItemCount();
        model.addAttribute("categories", categories);
        model.addAttribute("categoryForm", new Category());
        return "admin/categories";
    }

    @PostMapping("/categories")
    public String addCategory(@ModelAttribute("categoryForm") Category category) {
        categoryService.saveCategory(category);
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/{id}/edit")
    public String editCategory(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            // handle category not found (redirect or show error)
            return "redirect:/admin/categories";
        }
        model.addAttribute("category", category);
        return "admin/editCategory"; // name of your Thymeleaf template for edit page
    }


    @PostMapping("/categories/{id}")
    public String updateCategory(@PathVariable Long id, @ModelAttribute Category categoryForm) {
        categoryService.updateCategory(id, categoryForm);
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/admin/categories";
    }



    @GetMapping("/transactions")
    public String transactionsPage(Model model) {
        List<Transaction> transactions = transactionService.getAllTransactions();
        List<Supplier> suppliers = supplierService.getAllSuppliers();

        model.addAttribute("transactions", transactions);
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("transactionForm", new Transaction());

        // Add transaction types enum for dropdown
        model.addAttribute("transactionTypes", Transaction.TransactionType.values());

        return "admin/transactions";
    }

    @PostMapping("/transactions")
    public String addTransaction(
            @ModelAttribute("transactionForm") Transaction transaction,
            @RequestParam("supplierId") Long supplierId,
            @RequestParam("txnType") String txnTypeStr,
            @RequestParam("date") String dateStr,
            @RequestParam("totalValue") BigDecimal totalValue
    ) {
        Supplier supplier = supplierService.getSupplierById(supplierId);
        if (supplier == null) {
            // handle supplier not found error as needed
            return "redirect:/admin/transactions?error=supplierNotFound";
        }

        transaction.setSupplier(supplier);
        transaction.setTxnType(Transaction.TransactionType.valueOf(txnTypeStr.toUpperCase()));
        transaction.setDate(LocalDate.parse(dateStr));
        transaction.setTotalValue(totalValue);
        transaction.setStatus("Completed"); // or from form if needed

        transactionService.saveTransaction(transaction);

        return "redirect:/admin/transactions";
    }

    @GetMapping("/movements")
    public String movementsPage(Model model) {
        List<Movement> movements = movementService.getAllMovements(); // fetch latest from DB
        List<Items> items = itemService.getAllItems();                // for dropdown
        List<Location> locations = locationService.getAllLocations(); // for dropdown
        List<Supplier> suppliers = supplierService.getAllSuppliers(); // for dropdown

        model.addAttribute("movements", movements);       // movements for table rendering
        model.addAttribute("items", items);
        model.addAttribute("locations", locations);
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("movementForm", new Movement()); // form backing bean
        model.addAttribute("activePage", "movements");      // for sidebar active link

        return "admin/movements";
    }

    @PostMapping("/movements")
    public String addMovement(@ModelAttribute("movementForm") Movement movement) {
        movementService.saveMovement(movement);
        return "redirect:/admin/movements";  // redirect triggers GET above
    }


    @GetMapping("/suppliers")
    public String suppliersPage(Model model) {
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("supplierForm", new Supplier());
        return "admin/suppliers";
    }

    @PostMapping("/suppliers")
    public String addSupplier(@ModelAttribute("supplierForm") Supplier supplier) {
        supplierService.saveSupplier(supplier);
        return "redirect:/admin/suppliers";
    }

    @GetMapping("/locations")
    public String locationsPage(Model model) {
        List<Location> locations = locationService.getAllLocations();
        model.addAttribute("locations", locations);
        model.addAttribute("locationForm", new Location());
        model.addAttribute("activePage", "locations");  // set active page
        return "admin/locations";
    }

    @PostMapping("/locations")
    public String addLocation(@ModelAttribute("locationForm") Location location) {
        locationService.saveLocation(location);
        return "redirect:/admin/locations";
    }

}
