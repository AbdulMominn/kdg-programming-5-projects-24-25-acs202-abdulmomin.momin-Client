import 'bubbly-bg'
// eslint-disable-next-line no-undef
bubbly()


const searchResultsSection = document.getElementById('searchResultsSection')
const searchTermInput = document.getElementById('searchTerm')
const tableBody = document.getElementsByTagName('tbody')[0]
const searchForm = document.getElementById('searchForm')


async function searchMovies() {
    const response = await fetch(`/api/movies-info/search?search=${searchTermInput.value}`)
    if (response.status === 200) {
        tableBody.innerHTML = ''
        /**
         * @type {[{movieId:number, title:string, genre:string}]}
         */
        const movies = await response.json()
        for (const movie of movies) {
            tableBody.innerHTML += `
                        <tr>
                            <td>${movie.title}</td>
                            <td>${movie.genre}</td>
<!--&lt;!&ndash;                            <td><a href="/actorDetails/?id=${movie.actorid}">Details</a></td>&ndash;&gt;  lazing loading problem idk how to fix that-->
                        </tr>`
        }

        searchResultsSection.style.display = 'block'
    } else {
        searchResultsSection.style.display = 'none'
    }
}

function searchTextEntered() {
    if (searchTermInput.value.length > 0) {
        searchMovies()
    } else {
        searchResultsSection.style.display = 'none'
    }
}

searchTermInput.addEventListener('input', searchTextEntered)
searchForm.addEventListener('submit', e => e.preventDefault())

