const BASE_URL = 'http://localhost:8081'

/**
 * @param {number} directorId
 * @returns {Promise<{directorId: number, name: string, birthdate: string, numberOfAwards: number}|null>}
 */
export async function fetchDirector(directorId) {
    const response = await fetch(`${BASE_URL}/api/directors-info/${directorId}`, {
        headers: {
            Accept: 'application/json'
        }
    })

    if (response.ok) {
        return await response.json()
    } else {
        return null
    }
}

/**
 * @param {number} directorId
 * @param {string} name
 * @param {string} birthdate
 * @param {number} numberOfAwards
 * @returns {Promise<boolean>}
 */
export async function updateDirector(directorId, name, birthdate, numberOfAwards) {
    const response = await fetch(`${BASE_URL}/api/directors-info/${directorId}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            directorId,
            name,
            birthdate,
            numberOfAwards
        })
    })

    return response.ok
}
