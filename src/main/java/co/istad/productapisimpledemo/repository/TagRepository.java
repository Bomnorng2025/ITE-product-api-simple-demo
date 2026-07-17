package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
}
