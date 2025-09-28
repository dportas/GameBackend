// js/validators.js
export function validateEmail(email) {
  // RFC 5322-lite. Suficiente para front.
  const re = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/i;
  return re.test(String(email).trim());
}

export function validateUsername(username) {
  // 3-24 chars alfanuméricos + _ - .
  return /^[a-zA-Z0-9_.-]{3,24}$/.test(username.trim());
}

export function passwordScore(pw) {
  // Devuelve {score:0-4, warnings:[], suggestions:[]}
  const res = { score: 0, warnings: [], suggestions: [] };
  if (!pw || pw.length < 8) {
    res.warnings.push("Mínimo 8 caracteres.");
    return res;
  }
  let score = 0;
  if (pw.length >= 10) score++;
  if (/[a-z]/.test(pw) && /[A-Z]/.test(pw)) score++;
  if (/\d/.test(pw)) score++;
  if (/[^A-Za-z0-9]/.test(pw)) score++;
  res.score = Math.min(score, 4);
  if (res.score < 3) {
    res.suggestions.push("Usa mayúsculas y minúsculas.");
    res.suggestions.push("Incluye números y símbolos.");
  }
  return res;
}

export function passwordsMatch(a, b) {
  return a === b && b.length > 0;
}
