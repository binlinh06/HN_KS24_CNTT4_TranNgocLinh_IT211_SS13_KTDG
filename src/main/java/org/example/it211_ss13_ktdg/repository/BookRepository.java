package org.example.it211_ss13_ktdg.repository;

import org.example.it211_ss13_ktdg.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
