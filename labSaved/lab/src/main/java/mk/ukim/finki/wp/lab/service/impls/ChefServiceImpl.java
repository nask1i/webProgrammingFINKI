package mk.ukim.finki.wp.lab.service.impls;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.Gender;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.ChefService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public ChefServiceImpl(ChefRepository chefRepository,
                           DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Chef findById(Long id) {
        return chefRepository.findById(id).orElse(null);
    }

    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        Chef chef = chefRepository.findById(chefId)
                .orElseThrow(() -> new RuntimeException("Chef not found"));

        Dish dish = dishRepository.findByDishId(dishId);
        if (dish == null) {
            throw new RuntimeException("Dish not found");
        }

        dish.setChef(chef);
        dishRepository.save(dish);

        return chef;
    }

    @Override
    public void removeDishFromChef(Long chefId, String dishId) {
        Dish dish = dishRepository.findByDishId(dishId);
        if (dish != null && dish.getChef() != null
                && dish.getChef().getId().equals(chefId)) {
            dish.setChef(null);
            dishRepository.save(dish);
        }
    }

    @Override
    public Chef create(String firstName, String lastName, String bio, Gender gender) {
        Chef chef = new Chef(firstName, lastName, bio, gender);
        return chefRepository.save(chef);
    }

    @Override
    public void update(Long id, String firstName, String lastName,
                       String bio, Gender gender) {
        Chef chef = chefRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chef not found"));
        chef.setFirstName(firstName);
        chef.setLastName(lastName);
        chef.setBio(bio);
        chef.setGender(gender);
        chefRepository.save(chef);
    }

    @Override
    public void delete(Long id) {
        chefRepository.deleteById(id);
    }
}
