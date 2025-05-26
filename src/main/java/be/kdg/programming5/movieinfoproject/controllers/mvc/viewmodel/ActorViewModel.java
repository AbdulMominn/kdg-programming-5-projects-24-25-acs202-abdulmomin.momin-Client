package be.kdg.programming5.movieinfoproject.controllers.mvc.viewmodel;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public class ActorViewModel {

    @NotNull(message = "Birthdate is Required")
    @Past(message = "Birth date should be from the past")
    private LocalDate birthdate;

    @NotBlank(message = "Enter the Name of the Actor")
    private String name;

    @NotBlank(message = "Enter the Nationality of the Actor.")
    private String nationality;

    private int movieId;

    public ActorViewModel(LocalDate birthdate, String name, String nationality) {
        this.birthdate = birthdate;
        this.name = name;
        this.nationality = nationality;
    }


    public ActorViewModel() {
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
        System.out.println("Set movie id to " + movieId);
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return "ActorViewModel{" +
                "birthdate=" + birthdate +
                ", name='" + name + '\'' +
                ", nationality='" + nationality + '\'' +
                '}';
    }
}
