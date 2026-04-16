package sn.isi.l3gl.core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.isi.l3gl.core.entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
