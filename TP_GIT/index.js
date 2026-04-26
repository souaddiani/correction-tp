// addition(a, b)  et retourne la somme de a et b
function addition(a, b) {
  const x = Number(a), y = Number(b);
  if (Number.isNaN(x) || Number.isNaN(y)) return 0;
  return x + y; // simple addition, robuste aux NaN
}

// soustraction(a, b) et  retourne la différence de a et b
function soustraction(a, b) {
  return a - b;
}

if (require.main === module) {
  console.log("Résultat addition:", addition(5, 3));       
  console.log("Résultat soustraction:", soustraction(5, 3));
  console.log("Test NaN:", addition("abc", 3));          
}

module.exports = { addition, soustraction };

