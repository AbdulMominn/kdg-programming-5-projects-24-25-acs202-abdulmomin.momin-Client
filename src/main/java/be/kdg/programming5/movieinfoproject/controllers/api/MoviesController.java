package be.kdg.programming5.movieinfoproject.controllers.api;

import be.kdg.programming5.movieinfoproject.controllers.api.dtos.ActorInfoDto;
import be.kdg.programming5.movieinfoproject.controllers.api.dtos.MovieInfoDto;
import be.kdg.programming5.movieinfoproject.controllers.api.dtos.MovieInfoMapper;
import be.kdg.programming5.movieinfoproject.controllers.api.dtos.UpdateMovieDto;
import be.kdg.programming5.movieinfoproject.domain.Director;
import be.kdg.programming5.movieinfoproject.domain.Movie;
import be.kdg.programming5.movieinfoproject.domain.Role;
import be.kdg.programming5.movieinfoproject.security.CustomUserDetails;
import be.kdg.programming5.movieinfoproject.services.MovieService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController  // we are using this so we don't have to use response body annotation everytime for a method.
@RequestMapping("/api/movies-info")
public class MoviesController {
    private final MovieService movieService;
    private final MovieInfoMapper movieInfoMapper;

    public MoviesController(MovieInfoMapper movieInfoMapper, MovieService movieService) {
        this.movieInfoMapper = movieInfoMapper;
        this.movieService = movieService;
    }


    @GetMapping("{movieId}")
    public ResponseEntity<MovieInfoDto> getOneMovie(@PathVariable int movieId) {
        var movieInfo = movieService.getMovie(movieId);
        if (movieInfo == null) {
            return ResponseEntity.notFound().build(); //404
        }else{
            return ResponseEntity.ok(
                    movieInfoMapper.toMovieInfoDto(movieInfo));
        }
    }
    @GetMapping
    public ResponseEntity<List<MovieInfoDto>> getAllMovies() {
        var moviesInfo = movieService.getAllMovies();
        if (moviesInfo == null) {
            return ResponseEntity.noContent().build(); //204
        }else {
            return ResponseEntity.ok(
                    movieInfoMapper.toMovieInfoDtoList(moviesInfo)
            );
        }
    }
    @DeleteMapping("{movieId}")
    public ResponseEntity<Void> deleteMovie(@PathVariable int movieId, @AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest request) {
        var movieInfo = movieService.getMovie(movieId);

        if (movieInfo == null) {
            return ResponseEntity.notFound().build();
        }else if(!request.isUserInRole(Role.ADMIN.toString()) && !movieService.isUserMovieMaintainer(movieId, userDetails.getUserId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }else {
            movieService.deleteMovie(movieId);
            return ResponseEntity.noContent().build();

        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<MovieInfoDto>> SearchMovies(@RequestParam String search) {
        var searchResults = movieService.getSearchedMovies(search);
        if (searchResults==null) {
            return ResponseEntity.noContent().build();
        }else {
            return ResponseEntity.ok(
                    movieInfoMapper.toMovieInfoDtoList(searchResults)
            );
        }
    }
    //removed id from director constructor
    @PostMapping
    public ResponseEntity<MovieInfoDto> createNewMovie(@RequestBody @Valid MovieInfoDto movieInfoDto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        Director director = new Director(movieInfoDto.director().name(),movieInfoDto.director().birthDate(), movieInfoDto.director().numberOfAwards());
       var savedMovie= movieService.addMovie(
                movieInfoDto.budget(),
                director,
                movieInfoDto.duration(),
                movieInfoDto.genre(),
                movieInfoDto.releaseDate(),
                movieInfoDto.title(),
               userDetails.getUserId()
        );
       if (savedMovie == null) {
           return ResponseEntity.notFound().build(); //404
       } else {
           return new ResponseEntity<>(movieInfoMapper.toMovieInfoDto(savedMovie), HttpStatus.CREATED); //201
       }
    }
    @PatchMapping("{movieId}")
    public ResponseEntity<Void> updateMovie(@PathVariable int movieId, @RequestBody @Valid UpdateMovieDto updateMovieDto, @AuthenticationPrincipal CustomUserDetails userDetails, HttpServletRequest request) {
        if (request.isUserInRole(Role.ADMIN.toString()) || movieService.isUserMovieMaintainer(movieId, userDetails.getUserId())) {

            if (movieService.changeMovieInfo(movieId, updateMovieDto.budget(), updateMovieDto.releaseDate(), updateMovieDto.numberOfAwards()))
            {
                return ResponseEntity.noContent().build();
            }else {
                return ResponseEntity.notFound().build();
            }

        }else {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

    }

}
