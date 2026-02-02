package org.example.cafeapi.repository;

import org.example.cafeapi.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuRepo extends JpaRepository<MenuItem,Long> {
}
