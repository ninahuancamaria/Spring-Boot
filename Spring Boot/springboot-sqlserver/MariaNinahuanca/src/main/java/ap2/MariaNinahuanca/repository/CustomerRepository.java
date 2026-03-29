package ap2.MariaNinahuanca.repository;

import ap2.MariaNinahuanca.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    // Métodos personalizados si es necesario, por ejemplo:
    // List<Customer> findByState(String state);
}