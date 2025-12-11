package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {

    Dish findByDishId(String dishId);

    // requirement from the lab:
    List<Dish> findAllByChef_Id(Long chefId);
}
