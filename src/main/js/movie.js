import {header, token} from "./util/csrf.js";

const movieTitleInput = document.getElementById("title");
const movieGenreInput = document.getElementById("genre");
const movieDurationInput = document.getElementById("duration");
const movieBudgetInput = document.getElementById("budget");
const movieReleaseInput = document.getElementById("releaseDate");
const movieDirectorInputName = document.getElementById("directorName");
const movieDirectorInputBirth = document.getElementById("directorBirthdate");
const movieDirectorInputAwards = document.getElementById("directorNumberOfAwards");


const movieTableVar = document.getElementById("movieBodyTable");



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

const movieForm = document.getElementById("movieForm");
movieForm.addEventListener("submit", (event) => {
    event.preventDefault(); // prevent normal form submission
    addNewMovie();
});



//
// document.addEventListener("DOMContentLoaded", function () {
//
//     const movieTitleInput = document.getElementById("title");
//     const movieGenreInput = document.getElementById("genre");
//     const movieDurationInput = document.getElementById("duration");
//     const movieBudgetInput = document.getElementById("budget");
//     const movieReleaseInput = document.getElementById("releaseDate");
//     const movieDirectorInputName = document.getElementById("directorName");
//     const movieDirectorInputBirth = document.getElementById("directorBirthdate");
//     const movieDirectorInputAwards = document.getElementById("directorNumberOfAwards");
//
//     const movieTableVar = document.getElementById("movieBodyTable");
//
//     // Define the function that sends movie data to the backend
//     async function addNewMovie() {
//         console.log("addNewMovie function called"); // Log to check if it's being triggered
//
//         // Gather the values from the inputs
//         const title = movieTitleInput.value;
//         const genre = movieGenreInput.value;
//         const duration = movieDurationInput.value;
//         const budget = movieBudgetInput.value;
//         const releaseDate = movieReleaseInput.value;
//         const directorName = movieDirectorInputName.value;
//         const directorBirthDate = movieDirectorInputBirth.value;
//         const directorAwards = movieDirectorInputAwards.value;
//
//         // Log the captured data
//         console.log("Title:", title);
//         console.log("Genre:", genre);
//         console.log("Duration:", duration);
//         console.log("Budget:", budget);
//         console.log("Release Date:", releaseDate);
//         console.log("Director's Name:", directorName);
//         console.log("Director's Birth Date:", directorBirthDate);
//         console.log("Director's Awards:", directorAwards);
//
//         // Prepare the data to be sent
//         const movieData = {
//             title: title,
//             genre: genre,
//             duration: duration,
//             budget: budget,
//             releaseDate: releaseDate,
//             director: {
//                 name: directorName,
//                 birthDate: directorBirthDate,
//                 numberOfAwards: directorAwards
//             }
//         };
//
//         try {
//             // Send the data to the server using fetch API
//             const response = await fetch("/api/movies-info", {
//                 method: "POST",
//                 headers: {
//                     "Content-Type": "application/json"
//                 },
//                 body: JSON.stringify(movieData)  // Send the data as JSON
//             });
//
//             // Check if the request was successful
//             if (response.status === 201) {
//                 const createdMovie = await response.json();
//                 console.log("Movie Created:", createdMovie); // Log the created movie
//
//                 // Update the movie table with the new movie
//                 addMovieToTable({
//                     id: createdMovie.id,
//                     title: createdMovie.title,
//                     genre: createdMovie.genre,
//                     duration: createdMovie.duration,
//                     releaseDate: createdMovie.releaseDate,
//                     budget: createdMovie.budget
//                 });
//
//                 // Optionally reset the form after successful submission
//                 resetForm();
//             } else {
//                 const error = await response.text();
//                 alert(`Error: ${error}`);
//             }
//         } catch (error) {
//             console.error("Error:", error);
//             alert("An error occurred while adding the movie.");
//         }
//     }
//
//     // Function to update the movie table
//     function addMovieToTable(movieInfo) {
//         const tableRow = document.createElement("tr");
//         tableRow.id = `movie-id-${movieInfo.id}`;
//         tableRow.innerHTML = `
//             <td>${movieInfo.title}</td>
//             <td>${movieInfo.genre}</td>
//             <td>${movieInfo.duration}</td>
//             <td>${movieInfo.releaseDate}</td>
//             <td>${movieInfo.budget}</td>
//             <td>
//                 <div class="btn-container">
//                     <a href="/movieDetails/${movieInfo.id}">
//                         <button type="button" class="btn btn-success" data-bs-toggle="tooltip" title="View Details">
//                             <i class="bi bi-info-square-fill"></i>
//                         </button>
//                     </a>
//                     <button type="button" class="btn btn-danger delete-btn" data-bs-toggle="tooltip" title="Delete Movie">
//                         <i class="bi bi-trash3-fill"></i>
//                     </button>
//                 </div>
//             </td>
//         `;
//         movieTableVar.appendChild(tableRow);
//     }
//
//     // Function to reset the form fields
//     function resetForm() {
//         movieTitleInput.value = '';
//         movieGenreInput.value = '';
//         movieDurationInput.value = '';
//         movieBudgetInput.value = '';
//         movieReleaseInput.value = '';
//         movieDirectorInputName.value = '';
//         movieDirectorInputBirth.value = '';
//         movieDirectorInputAwards.value = '';
//     }
//
//     // Attach event listener to the form submit button
//     const addMovieButton = document.getElementById("addMovieButton"); // assuming there's a button with this id
//     if (addMovieButton) {
//         addMovieButton.addEventListener("click", addNewMovie);
//     }
//
// });   // need to ask the proffsor for the confusion for the add page

