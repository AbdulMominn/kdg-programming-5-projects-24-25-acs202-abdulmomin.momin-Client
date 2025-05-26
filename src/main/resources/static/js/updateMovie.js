import {token,header} from './util/csrf.js'

    const budgetUpdateInput = document.getElementById("budget");
    const releaseUpdateInput = document.getElementById("releaseDate");
    const AwardsUpdateInput = document.getElementById("directorNumberOfAwards");
    const InputId = document.getElementById("InputId")

    /**
     * @type {HTMLButtonElement}
     */
    const updateButton = document.getElementById("updateButton");

    async function updateMovieInfo() {
        const response = await fetch(`/api/movies-info/${InputId.value}`, {
            method: "PATCH",
            headers: {
                "Content-Type": "application/json",
                [header]: token
            },
            body: JSON.stringify({
                budget: parseInt(budgetUpdateInput.value),
                releaseDate: releaseUpdateInput.value,
                numberOfAwards: parseInt(AwardsUpdateInput.value)
            })
        });
        if (response.status === 204) {
            updateButton.disabled = true;
        } else {
            const error = await response.text();
            alert(`Error: ${error}`);
        }
    }

    updateButton.addEventListener('click', updateMovieInfo);
    budgetUpdateInput.addEventListener("input", () => updateButton.disabled = false);
    releaseUpdateInput.addEventListener("input", () => updateButton.disabled = false);
    AwardsUpdateInput.addEventListener("input", () => updateButton.disabled = false);

