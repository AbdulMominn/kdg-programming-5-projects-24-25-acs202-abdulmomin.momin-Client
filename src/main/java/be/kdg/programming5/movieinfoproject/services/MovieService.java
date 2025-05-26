package be.kdg.programming5.movieinfoproject.services;

import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Genre;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.repositories.ActorRepository;
import be.kdg.programming5.movieinfoproject.repositories.DirectorRepository;
import be.kdg.programming5.movieinfoproject.repositories.MovieRepository;
import be.kdg.programming5.movieinfoproject.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MovieService {

    //ATTRIBUTES
    private final MovieRepository movieRepository;
    private final DirectorRepository directorRepository;
    private final  ActorRepository actorRepository;
    private final UserRepository userRepository;


    //CONSTRUCTOR

    public MovieService(ActorRepository actorRepository, MovieRepository movieRepository, DirectorRepository directorRepository, UserRepository userRepository) {
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
        this.directorRepository = directorRepository;
        this.userRepository = userRepository;
    }

    //METHODS
    @Transactional
    public Movie addMovie(double budget, Director director, int duration, Genre genre, LocalDate releaseDate, String title, int userId) {

        Director existingdirector = directorRepository.findByNameAndBirthDate(director.getName(), director.getBirthDate());

        if (existingdirector == null) {
                existingdirector = directorRepository.save(director);// had to save manually cause not using cascade persists and stuff which automatically saves the director if new
        }

        var user  = userRepository.findById(userId).orElseThrow();

        Movie movie = new Movie(budget, existingdirector, duration, genre, releaseDate, title);
        movie.setMaintainer(user);

        return movieRepository.save(movie);
    }
    @Transactional
    public List<Movie> getAllMovies(){
        return movieRepository.findAllWithDirectorsAndMaintainer();
    }
    @Transactional
    public void deleteMovie(int id){
        Movie movie = movieRepository.findByMovieId(id);

        Director director = movie.getDirector();

        movieRepository.deleteByMovieId(id);

        boolean isDirectorExists = movieRepository.existsByDirector(director);
        if (!isDirectorExists) {
            directorRepository.delete(director);
        }
    }
    @Transactional
    public Movie getMovie(int id) {
        return movieRepository.findByIdWithDirectorAndMaintainer(id);
    }
    public List<Movie> getMoviesByGenre(Genre genre){
        return movieRepository.findMovieByGenre(genre);
    }
    public List<Movie> getMoviesByTitle(String title){
        return movieRepository.findMoviesByTitle(title);
    }
    @Transactional
    public Movie getMovieByTitle(String title){
        return movieRepository.findByTitle(title);
    }
    public boolean changeMovieInfo(int id, double budget, LocalDate releaseDate, int numberOfAwards){
        var movieInfo = movieRepository.findByIdWithDirectorAndMaintainer(id);
        if (movieInfo == null) {
            return false;
        }
        movieInfo.setBudget(budget);
        movieInfo.setReleaseDate(releaseDate);
        movieInfo.getDirector().setNumberOfAwards(numberOfAwards);
        Director existingDirector = movieInfo.getDirector();
        directorRepository.save(existingDirector); //saving the director first so that the value of the director also updates
        movieRepository.save(movieInfo);
        return true;
    }
    @Transactional
    public List<Movie> getSearchedMovies(String search){
        return movieRepository.findByTitleContainsIgnoreCase(search);
    }

    public boolean isUserMovieMaintainer(int movieId, int userId) {
        boolean isMaintainer;
        var maintainerAndMovie =  movieRepository.findByMovieIdAndMaintainer_UserId(movieId,userId);

        if (maintainerAndMovie != null) {
            isMaintainer = true;
        }else {
            isMaintainer = false;
        }

        return isMaintainer;
    }
}
