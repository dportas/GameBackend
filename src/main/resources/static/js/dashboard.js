import { getToken, clearToken } from "./auth.js";

const logoutLink = document.getElementById("logout-link");
const characterList = document.getElementById("character-list");

// 🚀 Verificar autenticación
const token = getToken();
if (!token) {
    window.location.href = "/login";
}

// 🚀 Logout
logoutLink.addEventListener("click", (e) => {
    e.preventDefault();
    clearToken();
    window.location.href = "/";
});

// 🚀 Cargar personajes
(async () => {
    try {
        const userId = 61; // aquí debes obtener el ID real del usuario autenticado
        const response = await fetch(`/api/characters/${userId}`, {
            headers: { "Authorization": `Bearer ${token}` }
        });


        if (!response.ok) throw new Error("No se pudieron cargar los personajes");

        const characters = await response.json();

        if (characters.length === 0) {
            characterList.innerHTML = "<li>No tienes personajes aún</li>";
        } else {
            characterList.innerHTML = characters
                .map(c => `<li>${c.name} — ${c.type} — Nivel ${c.level}</li>`)
                .join("");
        }

    } catch (err) {
        characterList.innerHTML = `<li>${err.message}</li>`;
    }
})();
