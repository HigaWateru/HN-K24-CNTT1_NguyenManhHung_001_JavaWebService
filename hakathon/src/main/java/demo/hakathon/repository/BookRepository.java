package demo.hakathon.repository;

import demo.hakathon.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
        @Query("select b from Book b where " +
                   "(b.isDeleted = false or b.isDeleted is null) and " +
                   "(:search is null or lower(b.title) like lower(concat('%', :search, '%') ) or " +
                   "lower(b.author) like lower(concat('%', :search, '%') ) )")
        Page<Book> searchBook(@Param("search") String search, Pageable pageable);
}
