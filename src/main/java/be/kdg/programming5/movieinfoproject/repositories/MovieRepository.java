package be.kdg.programming5.movieinfoproject.repositories;

import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import be.kdg.programming5.movieinfoproject.domain.Director;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    @Transactional
    void deleteByMovieId(int movieId);

    Movie findByMovieId(int movieId);

    boolean existsByDirector(Director director);

    @Query("SELECT m FROM Movie m JOIN FETCH m.director join fetch m.maintainer WHERE m.movieId = :id")
    Movie findByIdWithDirectorAndMaintainer(int id);

    @Query("SELECT m FROM Movie m JOIN FETCH m.director JOIN FETCH m.maintainer")
    List<Movie> findAllWithDirectorsAndMaintainer();


    @Query("SELECT m FROM Movie m JOIN FETCH m.director WHERE m.genre = :genre")
    List<Movie> findMovieByGenreWithDirector(@Param("genre") Genre genre);
    @Query("SELECT m FROM Movie m JOIN FETCH m.director WHERE UPPER(m.title) LIKE CONCAT(UPPER(:title), '%')")
    List<Movie> findMoviesByTitleWithDirector(String title);


    @Query("SELECT m FROM Movie m JOIN FETCH m.director WHERE UPPER(m.title) LIKE  UPPER(CONCAT('%', :title, '%')) ")
    List<Movie> findByTitleContainsIgnoreCase(String title);

    Movie findByMovieIdAndMaintainer_UserId(int movieId, long userId);

    @Query("""
            select movie
            from Movie movie
                left join fetch movie.maintainer
            where movie.movieId = :movieId
            """)
    Movie findByIdWithMaintainer(int movieId);

    @Query("""
            select movie
            from Movie movie
                left join fetch movie.maintainer
            """)
    List<Movie> findAllWithMaintainer();



}
