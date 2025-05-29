import {header, token} from "./util/csrf.js";
import * as Joi from 'joi'

const movieTitleInput = document.getElementById("title");
const movieGenreInput = document.getElementById("genre");
const movieDurationInput = document.getElementById("duration");
const movieBudgetInput = document.getElementById("budget");
const movieReleaseInput = document.getElementById("releaseDate");
const movieDirectorInputName = document.getElementById("directorName");
const movieDirectorInputBirth = document.getElementById("directorBirthdate");
const movieDirectorInputAwards = document.getElementById("directorNumberOfAwards");
const MovieForm = document.getElementById('movieForm')

const inputMap = new Map();
inputMap.set('title', movieTitleInput);
inputMap.set('genre', movieGenreInput);
inputMap.set('duration', movieDurationInput);
inputMap.set('budget', movieBudgetInput);
inputMap.set('releaseDate', movieReleaseInput);
inputMap.set('name', movieDirectorInputName);
inputMap.set('birthDate', movieDirectorInputBirth);
inputMap.set('numberOfAwards', movieDirectorInputAwards);

const movieSchema = Joi.object({
    title: Joi.string()
        .required()
        .messages({
            'string.empty': 'Enter the Title of the movie',
            'any.required': 'Enter the Title of the movie'
        }),
    genre: Joi.string()
        .required()
        .messages({
            'string.empty': 'Genre is required',
            'any.required': 'Genre is required'
        }),
    duration: Joi.number()
        .integer()
        .min(5)
        .max(1000)
        .required()
        .messages({
            'number.base': 'Duration must be a number',
            'number.min': 'Duration should be more than 5',
            'number.max': 'Duration should not exceed 500 minutes',
            'any.required': 'Duration is required'
        }),
    budget: Joi.number()
        .min(0)
        .required()
        .messages({
            'number.base': 'Budget must be a number',
            'number.min': 'Budget should be a positive number.',
            'any.required': 'Budget is required'
        }),
    releaseDate: Joi.date()
        .required()
        .messages({
            'date.base': 'Enter a valid date',
            'any.required': 'Enter the Release date of the movie'
        }),
    director: Joi.object({
        name: Joi.string().required(),
        birthDate: Joi.date().required(),
        numberOfAwards: Joi.number().integer().min(0).required()
    }).required()
});


async function tryAddingNewMovieValidation() {
    const movieObject = {
        title: movieTitleInput.value,
        genre: movieGenreInput.value,
        duration: Number(movieDurationInput.value),
        budget: Number(movieBudgetInput.value),
        releaseDate: movieReleaseInput.value,
        director: {
            name: movieDirectorInputName.value,
            birthDate: movieDirectorInputBirth.value,
            numberOfAwards: Number(movieDirectorInputAwards.value)
        }
    };

    inputMap.forEach(input => {
        input.setCustomValidity('')
        if (input.nextElementSibling) {
            input.nextElementSibling.innerHTML = ''
        }
    })

    MovieForm.classList.add('was-validated')

    const validationResult = movieSchema.validate(movieObject, { abortEarly: false })

    if (validationResult.error) {
        for (const detail of validationResult.error.details) {
            const path = detail.path;
            const key = path.length === 2 ? path[1] : path[0];
            const inputEl = inputMap.get(key)
            if (inputEl) {
                inputEl.setCustomValidity(detail.message)
                if (inputEl.nextElementSibling) {
                    inputEl.nextElementSibling.innerHTML = detail.message
                }
            }
        }
    } else {
        await addNewMovie()
        MovieForm.reset()
        MovieForm.classList.remove('was-validated')
    }
}



async function addNewMovie() {
    console.log("addNewMovie function called"); // Log to check if it's being triggered
    const response = await fetch("/api/movies-info",
        {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                [header]: token
            },
            body: JSON.stringify({
                duration:movieDurationInput.value ,
                budget:movieBudgetInput.value ,
                title: movieTitleInput.value,
                releaseDate: movieReleaseInput.value,
                genre: movieGenreInput.value,
                director: {
                    name: movieDirectorInputName.value,
                    birthDate: movieDirectorInputBirth.value ,
                    numberOfAwards: movieDirectorInputAwards.value,
                }
            })
        });
    if (response.status === 201){
        const createdMovie = await response.json();
        console.log("Movie Created:", createdMovie);// Log the created movie
        if (document.getElementById("movieBodyTable")) {
            addMovieToTable({
                id: createdMovie.id,
                title: createdMovie.title,
                genre: createdMovie.genre,
                duration: createdMovie.duration,
                releaseDate: createdMovie.releaseDate,
                budget: createdMovie.budget
            });
        }

        // Show success message
        const successAlert = document.getElementById("successAlert");
        successAlert.style.display = "block";
        successAlert.classList.add("show");

        setTimeout(() => {
            successAlert.classList.remove("show"); // fade out
            setTimeout(() => {
                successAlert.style.display = "none";
            }, 300); // wait for fade to finish
        }, 3000);

    }else {
        const error = await response.text();
        alert(`Error: ${error}`);
    }
}


/**
 * @param {{
 *      id: number,
 *      title: string,
 *      genre: string,
 *      duration: number,
 *      releaseDate: date,
 *      budget: number,
 * }} movieInfo
 */

function addMovieToTable(movieInfo) {
    const movieTableVar = document.getElementById("movieBodyTable");
    if (!movieTableVar) return; // Do nothing if table not present

    const tableRow = document.createElement("tr");
    tableRow.id = `movie-id-${movieInfo.id}`;
    tableRow.innerHTML = `
        <td>${movieInfo.title}</td>
        <td>${movieInfo.genre}</td>
        <td>${movieInfo.duration}</td>
        <td>${movieInfo.releaseDate}</td>
        <td>${movieInfo.budget}</td>
         <td>
              <div class="btn-container">
                <a href="/movieDetails/${movieInfo.id}">
                  <button type="button" class="btn btn-success" data-bs-toggle="tooltip" title="View Details"><i
                          class="bi bi-info-square-fill"></i>
                  </button>
                </a>
                <button type="button" class="btn btn-danger delete-btn" data-bs-toggle="tooltip" title="Delete Movie">
                    <i class="bi bi-trash3-fill" ></i>
                  </button>
              </div>
            </td>
    `
    movieTableVar.appendChild(tableRow);
}

const addMovieBtn = document.getElementById("addMovieBtn");
addMovieBtn.addEventListener("click", (event) => {
    event.preventDefault();
    tryAddingNewMovieValidation();
});

