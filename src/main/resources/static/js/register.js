import { setToken } from "./auth.js";

document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("register-form");
  const username = document.getElementById("username");
  const email = document.getElementById("email");
  const password = document.getElementById("password");
  const repeatPassword = document.getElementById("repeat-password");
  const messageBox = document.getElementById("message");

  form.addEventListener("submit", async (e) => {
    e.preventDefault();

    let valid = true;
    let messages = [];

    if (username.value.trim().length < 3) {
      valid = false;
      messages.push("⚠️ El nombre de usuario debe tener al menos 3 caracteres.");
    }
    if (!email.value.includes("@") || !email.value.includes(".")) {
      valid = false;
      messages.push("⚠️ Introduce un correo electrónico válido.");
    }
    if (password.value.length < 6) {
      valid = false;
      messages.push("⚠️ La contraseña debe tener al menos 6 caracteres.");
    }
    if (password.value !== repeatPassword.value) {
      valid = false;
      messages.push("⚠️ Las contraseñas no coinciden.");
    }

    if (!valid) {
      const errorList = document.createElement("ul");
      messages.forEach(msg => {
        const li = document.createElement("li");
        li.textContent = msg;
        errorList.appendChild(li);
      });
      messageBox.innerHTML = "";
      messageBox.appendChild(errorList);
      messageBox.classList.remove("success");
      messageBox.classList.add("error");
      return;
    }

    try {
      const response = await fetch("/auth/register", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          username: username.value,
          email: email.value,
          password: password.value,
          role: "USER" // 👈 Asegura que se incluya
        })
      });

      if (response.ok) {
        const data = await response.json();
        const token = data.token;

       setToken(token);

        messageBox.textContent = "✅ Usuario registrado con éxito. Redirigiendo en unos segundos...";
        messageBox.classList.remove("error");
        messageBox.classList.add("success");
        form.reset();

        // Redirección después de 10 segundos
        setTimeout(() => {
          window.location.href = "/dashboard";
        }, 3000); // 10 segundos = 10000 ms
      } else {
        const error = await response.text();
        messageBox.textContent = "❌ Error: " + error;
        messageBox.classList.remove("success");
        messageBox.classList.add("error");
      }
    } catch (err) {
      messageBox.textContent = "❌ Error de conexión con el servidor";
      messageBox.classList.remove("success");
      messageBox.classList.add("error");
    }
  });
});
