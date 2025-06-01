import { fetchDirector, updateDirector } from './fetch-calls.js'

const directorIdInput = document.getElementById('director-id')
const loadButton = document.getElementById('load-button')
const directorNameInput = document.getElementById('director-name')
const directorDobInput = document.getElementById('director-dob')
const directorAwardsInput = document.getElementById('director-awards')
const updateButton = document.getElementById('update-button')

loadButton.addEventListener('click', loadDirector)

directorNameInput.addEventListener('input', () => updateButton.disabled = false)
directorDobInput.addEventListener('input', () => updateButton.disabled = false)
directorAwardsInput.addEventListener('input', () => updateButton.disabled = false)

updateButton.addEventListener('click', async () => {
    const updateSuccess = await updateDirector(
        directorIdInput.value,
        directorNameInput.value,
        directorDobInput.value,
        directorAwardsInput.value
    )
    if (updateSuccess) {
        updateButton.disabled = true
        alert('Director updated successfully!')
    } else {
        alert('Update failed')
    }
})

async function loadDirector() {
    const directorId = parseInt(directorIdInput.value, 10)
    const director = await fetchDirector(directorId)

    if (!director) {
        alert('Director not found')
        return
    }

    directorNameInput.value = director.name
    directorDobInput.value = director.birthDate
    directorAwardsInput.value = director.numberOfAwards
    updateButton.disabled = true
}

