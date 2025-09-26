package com.zodiac.zodiac_app.repository;

import com.zodiac.zodiac_app.model.Zodiac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZodiacRepository extends JpaRepository<Zodiac, Long> {
}
