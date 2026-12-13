
package com.foodwaste.foodexpiryalert;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "*")
public class FoodController {

    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @PostMapping("/add")
    public FoodItem addFood(@RequestBody FoodItem food) {
        return foodRepository.save(food);
    }

    @GetMapping("/all")
    public List<FoodItem> getAllFood() {
        return foodRepository.findAll();
    }

    @GetMapping("/alerts")
    public List<FoodItem> getExpiringFood() {
        return foodRepository.findAll().stream()
                .filter(food ->
                    food.getStatus().equals("EXPIRING SOON")
                    || food.getStatus().equals("EXPIRED"))
                .toList();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFood(@PathVariable Long id) {

        if (foodRepository.existsById(id)) {
            foodRepository.deleteById(id);
            return "Food item deleted successfully!";
        }

        return "Food item not found!";
    }
}
