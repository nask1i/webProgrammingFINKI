package mk.ukim.finki.wp.lab.service.impls;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;
    private final ChefRepository chefRepository;

    public DishServiceImpl(DishRepository dishRepository,
                           ChefRepository chefRepository) {
        this.dishRepository = dishRepository;
        this.chefRepository = chefRepository;
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public List<Dish> listDishesByChef(Long chefId) {
        return dishRepository.findAllByChef_Id(chefId);
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElse(null);
    }

    @Override
    public Dish create(String dishId, String name, String cuisine,
                       int preparationTime, Long chefId) {

        Dish dish = new Dish(dishId, name, cuisine, preparationTime);

        if (chefId != null) {
            Chef chef = chefRepository.findById(chefId)
                    .orElseThrow(() -> new RuntimeException("Chef not found"));
            dish.setChef(chef);
        }

        return dishRepository.save(dish);
    }

    @Override
    public Dish update(Long id, String dishId, String name, String cuisine,
                       int preparationTime, Long chefId) {

        Dish existing = dishRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dish not found"));

        existing.setDishId(dishId);
        existing.setName(name);
        existing.setCuisine(cuisine);
        existing.setPreparationTime(preparationTime);

        if (chefId != null) {
            Chef chef = chefRepository.findById(chefId)
                    .orElseThrow(() -> new RuntimeException("Chef not found"));
            existing.setChef(chef);
        } else {
            existing.setChef(null);
        }

        return dishRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        dishRepository.deleteById(id);
    }
}
