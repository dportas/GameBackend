import { setToken } from "./auth.js";

const form = document.getElementById("login-form");
const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");
const togglePasswordBtn = document.querySelector(".toggle-password");
const messageBox = document.getElementById("login-message");

form.addEventListener("submit", async (e) => {
    e.preventDefault();
    messageBox.textContent = "";
    messageBox.className = "";

    const email = emailInput.value.trim();
    const password = passwordInput.value;

    if (!email || !password) {
        messageBox.textContent = "Por favor completa todos los campos";
        messageBox.classList.add("error");
        return;
    }

    messageBox.textContent = "Conectando...";

    try {
        const response = await fetch("/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username: email, password })
        });

        if (!response.ok) {
            const errorData = await response.json().catch(() => null);
            throw new Error(errorData?.message || "Credenciales incorrectas");
        }

        const data = await response.json();
        setToken(data.token);

        messageBox.textContent = "¡Login exitoso! Redirigiendo...";
        messageBox.classList.add("success");

        setTimeout(() => {
            window.location.href = "/dashboard";
        }, 1500);

    } catch (err) {
        messageBox.textContent = err.message;
        messageBox.classList.add("error");
    }
});