import {header, token} from "./util/csrf.js";
import { animate } from 'animejs'

const deleteButtons = document.querySelectorAll('.delete-btn')
for (const deleteButton of deleteButtons) {
    deleteButton.addEventListener("click", deleteMovie)
}
async function deleteMovie(event) {

    const tableRow = event.target.closest('tr') // button > div > td > tr
    const movieId = parseInt(tableRow.id.substring(
        tableRow.id.lastIndexOf('-') + 1)) // name is saved as movie-id-{movieID}|checks the position of last hyphen then add 1 so that after hyphen all the numbers are read
    // DELETE http://localhost:8080/api/movie-info/1
    console.log('tableRow id:', tableRow.id, 'parsed movieId:', movieId);
    const response = await fetch(`/api/movies-info/${movieId}`,
        {
            method: "DELETE",
            headers: {[header]: token}
        })
    if (response.status === 204) {
        animate(
            tableRow,
            {
                opacity: 0.0,
                ease: 'linear',
                duration: 600,
                onComplete: function() {
                    tableRow.parentNode.removeChild(tableRow)
                }
            }
        )
    }
}