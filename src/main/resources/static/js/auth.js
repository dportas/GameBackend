// ================================
 // auth.js - Manejo de JWT y API
 // ================================

 // Obtener token almacenado
 export function getToken() {
   return localStorage.getItem("jwt");
 }

 // Guardar token
 export function setToken(token) {
   localStorage.setItem("jwt", token);
 }

 // Borrar token (logout)
 export function clearToken() {
   localStorage.removeItem("jwt");
 }

 // Llamadas al backend con JWT automático
 export async function api(endpoint, options = {}) {
   const token = getToken();

   const headers = {
     "Content-Type": "application/json",
     ...options.headers,
   };

   if (token) {
     headers["Authorization"] = `Bearer ${token}`;
   }

   const response = await fetch(endpoint, {
     ...options,
     headers,
   });

   if (!response.ok) {
     // Si el token expiró o no es válido → 401/403
     if (response.status === 401 || response.status === 403) {
       clearToken();
       window.location.href = "login.html";
     }

     const errorText = await response.text();
     throw new Error(`Error ${response.status}: ${errorText}`);
   }

   // Si la respuesta tiene contenido JSON
   const contentType = response.headers.get("content-type");
   if (contentType && contentType.includes("application/json")) {
     return response.json();
   }

   // Para respuestas en texto
   return response.text();
 }
